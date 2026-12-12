package com.acme.billing.retention;

/** v2 内层计费体。 */
public final class InnerFeeV2 implements InnerFeeRule {
	@Override public String version() { return "v2"; }

	@Override public double rate() { return 0.08; }
}
