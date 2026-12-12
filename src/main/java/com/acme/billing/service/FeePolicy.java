package com.acme.billing.service;

import com.acme.billing.domain.Invoice;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** 滞纳金策略：逾期 31–90 天按日计收。 */
public class FeePolicy {
	private final double ratePerDay;

	public FeePolicy(double ratePerDay) { this.ratePerDay = ratePerDay; }

	/** 基线策略；普通策略没有。 */
	public FeePolicy parent() { return null; }

	/** 兜底策略；普通策略没有。 */
	public FeePolicy fallback() { return null; }

	/** 滞纳金（分）；不在计收区间时返回 0。 */
	public long feeCents(Invoice invoice, LocalDate today) {
		long overdueDays = ChronoUnit.DAYS.between(invoice.issuedOn().plusDays(30), today);
		if (overdueDays <= 0 || overdueDays > 60) {
			return 0;
		}
		return Math.round(invoice.totalCents() * ratePerDay * overdueDays);
	}
}
