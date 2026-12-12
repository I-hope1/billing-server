package com.acme.billing.service;

/** 待办服务：所有入账动作的入口。 */
public class PendingService {
	private final PendingStore  store;
	private final LedgerService ledger;

	public PendingService(PendingStore store, LedgerService ledger) {
		this.store  = store;
		this.ledger = ledger;
	}

	public void submit(String id, long amountCents) {
		store.put(id, amountCents);
	}

	/** 取消待办并记账。 */
	public void cancel(String id, String reason) {
		Long amount = store.remove(id);
		if (amount != null) {
			ledger.post("pending-cancel:" + id + "=" + amount + ":" + reason);
		}
	}

	/** 欠账结清并入账。 */
	public void settle(String id) {
		Long amount = store.remove(id);
		if (amount != null) {
			ledger.post("pending-settle:" + id + "=" + amount);
		}
	}

	/** 新批次替换旧待办。 */
	public void replace(String id, long amountCents) {
		store.put(id, amountCents);
	}

	public Long debtOf(String id) { return store.get(id); }
}
