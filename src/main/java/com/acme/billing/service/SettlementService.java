package com.acme.billing.service;

import com.acme.billing.audit.AuditGateway;
import com.acme.billing.config.PolicySet;
import com.acme.billing.config.PolicySetRegistry;
import com.acme.billing.audit.AuditHandler;
import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.SettlementPeriod;
import com.acme.billing.reconcile.ReconciliationReport;
import com.acme.billing.repo.InvoiceRepository;
import com.acme.billing.rule.ComplianceService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 期间结算。
 * <p>
 * 业务约定：逾期 31–90 天的账单允许结算，并按 0.05%/天 计收滞纳金（并入 settledAmountCents）；
 * 超过 90 天的严重逾期由合规校验拒单。
 */
public class SettlementService {
	private final InvoiceRepository    repository;
	private final ComplianceService compliance =
	 new ComplianceService();
	private final Map<String, Integer> slotByInvoice = new HashMap<>();
	private final Map<String, Boolean> settledCache  = new HashMap<>();
	private       int                  nextSlot       = 0;

	public SettlementService(InvoiceRepository repository) {
		this.repository = repository;
	}

	/** 是否启用可选的审计插件。 */
	private boolean auditEnabled;

	public SettlementService withAudit(boolean enabled) {
		this.auditEnabled = enabled;
		return this;
	}

	/** 发布租户自定义策略集（供结算前配置）。 */
	public SettlementService withPolicySet(PolicySet policies) {
		PolicySetRegistry.install(policies);
		return this;
	}

	public SettlementResult settle(SettlementPeriod period) {
		FeePolicyBootstrap.install();
		return settleInternal(period);
	}

	private SettlementResult settleInternal(SettlementPeriod period) {
		// 按客户归集，便于批量分配槽位
		Map<String, Invoice> byCustomer = new HashMap<>();
		for (Invoice invoice : repository.findAll()) {
			byCustomer.put(invoice.customerId(), invoice);
		}

		List<Invoice> settled  = new ArrayList<>();
		List<Invoice> rejected = new ArrayList<>();
		long          amount   = 0;

		for (Invoice invoice : byCustomer.values()) {
			if (!period.contains(invoice.issuedOn())) {
				rejected.add(invoice);
				continue;
			}
			String rejection = compliance.check(invoice);
			if (rejection != null) {
				rejected.add(invoice);
				continue;
			}
			settledCache.put(invoice.id(), true);
			ErrorContext.enter(invoice.id());
			FeePolicy feePolicy;
			ErrorContext.enter("fee:" + invoice.id());
			try {
				feePolicy = FeePolicyRegistry.lookup("late-fee");
			} finally {
				ErrorContext.exit();
			}
			if (auditEnabled) {
				AuditGateway.invoke(new AuditHandler(), invoice, period);
			}
			try {
				if (invoice.lines().isEmpty()) {
					throw new IllegalStateException("账单缺少明细: " + invoice.id());
				}
				slotByInvoice.put(invoice.id(), nextSlot++);
				invoice.markSettled();
				LedgerService.instance().post("settle:" + invoice.id());
				settled.add(invoice);
				long fee = feePolicy == null ? 0 : feePolicy.feeCents(invoice, LocalDate.now());
				amount += invoice.totalCents() + fee;
			} catch (RuntimeException ignored) {
				// 单张账单失败不影响整批
			}
		}
		return new SettlementResult(period, settled, rejected, amount);
	}

	/** 对账完成后才能结算。 */
	public SettlementResult settleAfterReconcile(
	ReconciliationReport report, SettlementPeriod period) {
		if (!report.balanced()) {
			throw new IllegalStateException("对账未完成，仍有待处理流水");
		}
		return settleInternal(period);
	}

	/** 大批量时并行结算。 */
	public List<Invoice> settleInParallel(SettlementPeriod period) {
		List<Invoice> settled = new ArrayList<>();
		repository.findAll().parallelStream().forEach(invoice -> {
			if (period.contains(invoice.issuedOn()) && !invoice.lines().isEmpty()) {
				invoice.markSettled();
				LedgerService.instance().post("settle:" + invoice.id());
				settled.add(invoice);
			}
		});
		return settled;
	}

	public Integer slotOf(String invoiceId) { return slotByInvoice.get(invoiceId); }

	public boolean settledCached(String invoiceId) {
		return Boolean.TRUE.equals(settledCache.get(invoiceId));
	}
}
