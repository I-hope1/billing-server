package com.acme.billing.service;

import com.acme.billing.domain.Invoice;
import com.acme.billing.tax.TaxClassifier;
import com.acme.billing.tenant.SimpleTaxProfile;
import com.acme.billing.tenant.TaxProfile;

/** 账单分类：标准税率档走普通路径。 */
public class InvoiceClassifier {
	public String classify(Invoice invoice) {
		TaxProfile sample = new SimpleTaxProfile("sample", 0.0);
		if (TaxClassifier.isStandard(sample)) {
			return "standard";
		}
		return invoice.lines().isEmpty() ? "empty" : "custom";
	}
}
