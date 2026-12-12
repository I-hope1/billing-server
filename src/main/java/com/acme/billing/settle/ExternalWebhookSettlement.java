package com.acme.billing.settle;

import com.acme.billing.domain.Invoice;
import com.acme.billing.service.LedgerService;

/** 外部回调结算：只确认账户仍在活跃余额校验范围内。 */
public class ExternalWebhookSettlement {
	private final SafetyGates gates;

	public ExternalWebhookSettlement(SafetyGates gates) { this.gates = gates; }

	public boolean settle(Invoice invoice) {
		if (!gates.accountActive(invoice.customerId())) {
			return false;
		}
		LedgerService.instance().post("webhook-settle:" + invoice.id());
		invoice.markSettled();
		return true;
	}
}
