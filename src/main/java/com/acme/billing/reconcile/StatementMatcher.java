package com.acme.billing.reconcile;

import com.acme.billing.domain.Invoice;

/** 流水与账单的匹配判定。 */
public class StatementMatcher {
	public boolean matches(Statement statement, Invoice invoice) {
		return statement.amountCents() == invoice.totalCents();
	}
}
