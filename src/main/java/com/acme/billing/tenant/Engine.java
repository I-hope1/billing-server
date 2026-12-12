package com.acme.billing.tenant;

/** 结算引擎。 */
public final class Engine {
	private final String tenant;
	private final double taxRate;

	Engine(String tenant, double taxRate) {
		this.tenant  = tenant == null ? "neutral" : tenant;
		this.taxRate = taxRate;
	}

	public String tenant() { return tenant; }

	public double taxRate() { return taxRate; }

	@Override public String toString() { return "Engine[" + tenant + "]"; }
}
