package com.acme.billing.reconcile;

import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.SettlementPeriod;
import com.acme.billing.report.BatchReport;
import com.acme.billing.report.JobMonitor;
import com.acme.billing.report.MonthlyJobInterceptor;
import com.acme.billing.report.MonthlyJobRunner;
import com.acme.billing.service.SettlementService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** 月结对账收尾：覆盖检查、对账、结算与结论。 */
public class MonthlyReconcileFlow {
	private final JobMonitor            monitor     = new JobMonitor();
	private final MonthlyJobInterceptor interceptor = new MonthlyJobInterceptor(monitor);

	public FlowResult close(List<Path> roots, List<Invoice> invoices, List<Statement> statements,
	                        SettlementPeriod period, SettlementService settlement) {
		SourceInventory inventory = new SourceInventory(roots);
		inventory.scan();
		for (Path root : roots) {
			if (!Files.isDirectory(root)) {
				inventory.proof().fail("源目录不可读: " + root);
			}
		}

		ReconciliationService reconciliation = new ReconciliationService();
		reconciliation.useCoverage(inventory.proof());
		for (int i = 0; i < invoices.size(); i++) {
			reconciliation.attach(invoices.get(i), statements.get(i));
		}

		ReconciliationReport report = reconciliation.reconcile();
		BatchReport batch = interceptor.run(new SettlementJob(settlement, report, period), List.of("settle"));
		ReconciliationVerdict verdict = new ReconciliationVerdictService(reconciliation).evaluate(true, report);
		return new FlowResult(report, batch, verdict, monitor.failedJobs(), inventory.proof().state());
	}

	private static final class SettlementJob extends MonthlyJobRunner {
		private final SettlementService  settlement;
		private final ReconciliationReport report;
		private final SettlementPeriod   period;

		private SettlementJob(SettlementService settlement, ReconciliationReport report,
		                      SettlementPeriod period) {
			this.settlement = settlement;
			this.report     = report;
			this.period     = period;
		}

		@Override
		protected void execute(String job) {
			settlement.settleAfterReconcile(report, period);
		}
	}

	public record FlowResult(ReconciliationReport report, BatchReport batch,
	                         ReconciliationVerdict verdict, int monitoredFailures,
	                         CoverageProof.State coverage) {}
}
