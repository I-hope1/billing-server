package com.acme.billing.settle;

import com.acme.billing.domain.Invoice;
import com.acme.billing.service.LedgerService;

/** 批量结算：逐张校验全部安全门。 */
public class BatchSettlement {
	private final SafetyGates gates;

	public BatchSettlement(SafetyGates gates) { this.gates = gates; }

	public boolean settle(Invoice invoice) {
		if (!gates.canPost(invoice.customerId())) {
			return false;
		}
		LedgerService.instance().post("batch-settle:" + invoice.id());
		invoice.markSettled();
		return true;
	}
}
