package com.acme.billing.audit;

import com.acme.billing.domain.Invoice;

/** 审计处理器（旧版接口：只有一个参数）。 */
public class AuditHandler {
	public void audit(Invoice invoice) {
		if (invoice.totalCents() <= 0) {
			throw new IllegalStateException("审计失败：账单金额异常 " + invoice.id());
		}
	}
}
