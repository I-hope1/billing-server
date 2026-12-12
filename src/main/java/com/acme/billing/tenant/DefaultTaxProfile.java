package com.acme.billing.tenant;

/** 默认税率档。 */
public final class DefaultTaxProfile {
	public static final TaxProfile STANDARD;

	static {
		String tenant = TenantContext.current();
		double rate = TenantContext.currentRate();
		System.out.println("SENTINEL:DefaultTaxProfile:" + tenant + ":" + rate);
		STANDARD = new TaxProfile(tenant == null ? "neutral" : tenant, rate);
	}

	private DefaultTaxProfile() {}
}
