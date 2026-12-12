package com.acme.billing.retention;

/** v2 新外层计费体。 */
public final class NewOuterFlow {
	public long execute(long subtotal) {
		InnerFeeRule inner = InnerRuleRegistry.resolve("fee-inner");
		long base = subtotal - 2000;
		return Math.round(base * inner.rate());
	}
}
