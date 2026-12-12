package com.acme.billing.retention;

/** v1 外层计费体。 */
public final class LegacyOuterFlow {
	public long execute(long subtotal) {
		InnerFeeRule inner = InnerRuleRegistry.resolve("fee-inner");
		long base = subtotal - 1000;
		return Math.round(base * inner.rate());
	}
}
