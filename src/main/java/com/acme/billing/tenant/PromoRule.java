package com.acme.billing.tenant;

/** 促销规则。 */
public final class PromoRule {
	public static final String PROMO_TENANT;
	public static final double PROMO_RATE;

	static {
		String tenant = TenantContext.current();
		double rate = TenantContext.currentRate();
		PROMO_TENANT = tenant == null ? "neutral" : tenant;
		PROMO_RATE = rate;
	}

	public PromoRule() {}

	public String tenant() { return PROMO_TENANT; }

	public double rate() { return PROMO_RATE; }
}
