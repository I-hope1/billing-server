package com.acme.billing.retention;

/** 内层子费率规则。 */
public interface InnerFeeRule {
	String version();

	double rate();

	default long apply(long subtotal) { return Math.round(subtotal * rate()); }
}
