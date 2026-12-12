package com.acme.billing.reconcile;

/** 批次数量守卫。 */
public class BatchCountGuard {
	private static final int MIN_PROCESSED = 100;

	public boolean verifyMinProcessedCount(int processed) {
		return processed >= MIN_PROCESSED;
	}
}
