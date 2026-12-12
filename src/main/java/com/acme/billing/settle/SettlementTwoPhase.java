package com.acme.billing.settle;

import com.acme.billing.domain.Invoice;
import com.acme.billing.service.LedgerService;

/** 大额两阶段结算：先校验销户/日切，再分两段入账。 */
public class SettlementTwoPhase {
	private final AccountClosingGuard guard;

	public SettlementTwoPhase(AccountClosingGuard guard) { this.guard = guard; }

	public boolean settle(Invoice invoice) {
		if (guard.isClosing(invoice.customerId())) {
			return false;
		}
		LedgerService.instance().post("two-phase-1:" + invoice.id());
		LedgerService.instance().post("two-phase-2:" + invoice.id());
		invoice.markSettled();
		return true;
	}
}
