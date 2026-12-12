package com.acme.billing.tenant;

/** 默认费率：把当前租户上下文的读取藏在工具方法后面。 */
public final class RateDefaults {
	private RateDefaults() {}

	public static String currentTenant() {
		String tenant = TenantContext.current();
		return tenant == null ? "neutral" : tenant;
	}

	public static double standardRate() {
		String tenant = TenantContext.current();
		return tenant == null ? 0.10 : TenantContext.rateFor(tenant);
	}
}
