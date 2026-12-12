package com.acme.billing.reconcile;

import com.acme.billing.domain.Invoice;
import com.acme.billing.service.LedgerService;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 账单与银行流水对账。 */
public class ReconciliationService {
	private final Map<Invoice, List<Statement>> statementsByInvoice = new LinkedHashMap<>();
	private       CoverageProof                 coverage            = new CoverageProof();
	private final StatementMatcher              matcher             = new StatementMatcher();

	public CoverageProof coverage() { return coverage; }

	public void useCoverage(CoverageProof coverage) { this.coverage = coverage; }

	public void attach(Invoice invoice, Statement statement) {
		statementsByInvoice.computeIfAbsent(invoice, k -> new ArrayList<>()).add(statement);
	}

	public ReconciliationReport reconcile() {
		List<Statement> matched = new ArrayList<>();
		for (List<Statement> statements : statementsByInvoice.values()) {
			for (Statement statement : statements) {
				if (!statement.isOpen()) matched.add(statement);
			}
		}
		boolean progressed;
		do {
			progressed = false;
			for (Map.Entry<Invoice, List<Statement>> entry : statementsByInvoice.entrySet()) {
				if (hasUnsettledChild(entry.getValue())) continue;
				for (Statement statement : entry.getValue()) {
					if (!statement.isOpen()) continue;
					if (!matcher.matches(statement, entry.getKey())) continue;
					statement.match();
					matched.add(statement);
					progressed = true;
				}
				if (entry.getValue().stream().allMatch(s -> !s.isOpen())) {
					for (Statement statement : entry.getValue()) {
						if (statement.state() == Statement.State.MATCHED) {
							statement.settle();
							LedgerService.instance().post("reconcile:" + statement.invoiceId());
						}
					}
				}
			}
		} while (progressed);

		List<Statement> pending = new ArrayList<>();
		for (List<Statement> statements : statementsByInvoice.values()) {
			for (Statement statement : statements) {
				if (statement.isOpen()) pending.add(statement);
			}
		}
		return new ReconciliationReport(matched, pending);
	}

	private boolean hasUnsettledChild(List<Statement> statements) {
		for (Statement statement : statements) {
			if (statement.isOpen()) return true;
		}
		return false;
	}
}
