package com.acme.billing.settle;

import com.acme.billing.domain.Invoice;
import com.acme.billing.service.LedgerService;

/** 单行账单快路径：最常见的普通结算入口。 */
public class SettlementFastPath {
	public boolean settle(Invoice invoice) {
		if (invoice.lines().size() != 1) {
			return false;
		}
		LedgerService.instance().post("fast-settle:" + invoice.id());
		invoice.markSettled();
		return true;
	}
}
