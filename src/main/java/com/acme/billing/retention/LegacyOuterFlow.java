package com.acme.billing.retention;

/** v1 外层保留体：先按 v1 减免，再通过名字解析内层子规则。 */
public final class LegacyOuterFlow {
	public long execute(long subtotal) {
		InnerFeeRule inner = InnerRuleRegistry.resolve("fee-inner");
		long base = subtotal - 1000; // v1 外层减免
		return Math.round(base * inner.rate());
	}
}
