package com.acme.billing.service;

import com.acme.billing.config.TaxTable;
import com.acme.billing.domain.Invoice;

/** 税额计算。 */
public class TaxCalculator {
	public long taxOf(Invoice invoice, String category) {
		return Math.round(invoice.totalCents() * TaxTable.rateOf(category));
	}
}
