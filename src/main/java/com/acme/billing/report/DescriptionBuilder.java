package com.acme.billing.report;

import com.acme.billing.domain.Invoice;

/** 账单描述拼接。 */
public final class DescriptionBuilder {
	private static final StringBuilder BUF = new StringBuilder();

	private DescriptionBuilder() {}

	public static String describe(Invoice invoice) {
		return BUF.append(invoice.id()).append(':').append(invoice.totalCents()).toString();
	}
}
