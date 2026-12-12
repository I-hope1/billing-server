package com.acme.billing.tenant;

/** 默认税率档。 */
public final class DefaultTaxProfile implements TaxProfile {
	public static final DefaultTaxProfile STANDARD;

	private final String tenant;
	private final double rate;

	static {
		String tenant = RateDefaults.currentTenant();
		double rate = RateDefaults.standardRate();
		STANDARD = new DefaultTaxProfile(rate);
	}

	public DefaultTaxProfile(double rate) {
		this.tenant = RateDefaults.currentTenant();
		this.rate   = rate;
	}

	@Override public String tenant() { return tenant; }

	@Override public double rate() { return rate; }
}
