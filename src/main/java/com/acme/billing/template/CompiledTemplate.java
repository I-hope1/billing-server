package com.acme.billing.template;

/** 已编译模板。 */
public record CompiledTemplate(String key, long threshold, String childKind, long childAmount,
                               String amountBasis, String ancestorHost,
                               int generation, double compiledInnerRate) {
	public long apply(long subtotal) {
		long base = "net".equals(amountBasis) ? subtotal - 1000 : subtotal;
		long total = base - threshold;
		if ("points".equals(childKind)) {
			total -= childAmount;
		} else {
			total += childAmount;
		}
		return total;
	}
}
