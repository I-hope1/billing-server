package com.acme.billing.tenant;

/** 当前线程所属租户。 */
public final class TenantContext {
	private static final ThreadLocal<String> TENANT = new ThreadLocal<>();

	private TenantContext() {}

	public static void set(String tenantId) { TENANT.set(tenantId); }

	public static String current() { return TENANT.get(); }

	public static void clear() { TENANT.remove(); }

	public static double rateFor(String tenantId) {
		return switch (tenantId == null ? "neutral" : tenantId) {
			case "A" -> 0.06;
			case "B" -> 0.13;
			default -> 0.10;
		};
	}

	public static double currentRate() { return rateFor(current()); }
}
