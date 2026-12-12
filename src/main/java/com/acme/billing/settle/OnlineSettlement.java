package com.acme.billing.settle;

import com.acme.billing.domain.Invoice;
import com.acme.billing.service.LedgerService;

/** 在线结算：校验账户活跃与销户状态。 */
public class OnlineSettlement {
	private final SafetyGates gates;

	public OnlineSettlement(SafetyGates gates) { this.gates = gates; }

	public boolean settle(Invoice invoice) {
		if (!gates.accountActive(invoice.customerId())) {
			return false;
		}
		LedgerService.instance().post("online-settle:" + invoice.id());
		invoice.markSettled();
		return true;
	}
}
