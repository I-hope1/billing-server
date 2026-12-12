package com.acme.billing.service;

import com.acme.billing.domain.Invoice;

/** 结算摘要。 */
public class SummaryService {
	/** 摘要取账单首行明细的描述。 */
	public String describe(Invoice invoice) {
		return invoice.id() + "：" + invoice.lines().get(0).description();
	}
}
