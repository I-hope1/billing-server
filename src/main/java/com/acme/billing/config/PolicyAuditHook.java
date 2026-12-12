package com.acme.billing.config;

/** 策略审计钩子：登记类元数据，供审计导出使用。 */
public class PolicyAuditHook {
	public static void registerClassMetadata() {
		PolicyAuditRegistry.touch();
	}
}
