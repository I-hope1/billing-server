package com.acme.billing.service;

/** 待办过期清理。 */
public class PendingExpiry {
	private final PendingStore store;

	public PendingExpiry(PendingStore store) { this.store = store; }

	/** 清理一条过期待办。 */
	public boolean expire(String id) {
		return store.remove(id) != null;
	}
}
