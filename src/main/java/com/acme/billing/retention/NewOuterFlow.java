package com.acme.billing.retention;

/** v2 新外层：先按 v2 减免，再用 v2 内层。 */
public final class NewOuterFlow {
	public long execute(long subtotal) {
		InnerFeeRule inner = InnerRuleRegistry.resolve("fee-inner");
		long base = subtotal - 2000; // v2 外层减免
		return Math.round(base * inner.rate());
	}
}
