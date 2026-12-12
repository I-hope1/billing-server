package com.acme.billing.retention;

/** v1 内层计费体。 */
public final class InnerFeeV1 implements InnerFeeRule {
	@Override public String version() { return "v1"; }

	@Override public double rate() { return 0.05; }
}
