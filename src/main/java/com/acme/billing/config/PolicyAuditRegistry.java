package com.acme.billing.config;

/** 审计元数据登记表。 */
public final class PolicyAuditRegistry {
	private PolicyAuditRegistry() {}

	static void touch() {
		DependentBindings.rememberDefaults();
	}
}
