package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;

/** 默认费率策略配置。 */
public class PolicyConfig {
	public static final PolicySet DEFAULT = new PolicySet();

	static {
		PolicyAuditHook.registerClassMetadata();
		DEFAULT.add("late-fee", new FeePolicy(0.0005));
		DEFAULT.add("special", new FeePolicy(0.0008));
	}
}
