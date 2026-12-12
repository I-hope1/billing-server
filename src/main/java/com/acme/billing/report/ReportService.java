package com.acme.billing.report;

import com.acme.billing.config.PolicySet;
import com.acme.billing.config.PolicySetRegistry;
import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.SettlementPeriod;
import com.acme.billing.repo.InvoiceRepository;

/**
 * 期间报表：预计算每日入账金额。
 * <p>
 * 调用方保证账单已按期间筛过，这里只做汇总。
 */
public class ReportService {
	private final InvoiceRepository repository;

	public ReportService(InvoiceRepository repository) {
		this.repository = repository;
	}

	public PeriodMatrix build(SettlementPeriod period) {
		PolicySet policies = PolicySetRegistry.active();
		if (policies.size() == 0) {
			throw new IllegalStateException("未装配费率策略");
		}
		PeriodMatrix matrix = new PeriodMatrix(period);
		for (Invoice invoice : repository.findAll()) {
			matrix.add(invoice);
		}
		return matrix;
	}
}
