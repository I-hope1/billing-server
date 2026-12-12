package com.acme.billing.rule;

import com.acme.billing.domain.Invoice;

import java.time.LocalDate;

/** 严重逾期（超过 90 天）账单拒单。 */
public class OverdueRule implements SettlementRule {
	private final LocalDate today;

	public OverdueRule(LocalDate today) { this.today = today; }

	@Override
	public String name() { return "severe-overdue"; }

	@Override
	public String check(Invoice invoice) {
		return invoice.issuedOn().plusDays(90).isBefore(today)
		 ? "账单严重逾期（超过 90 天）: " + invoice.id()
		 : null;
	}
}
