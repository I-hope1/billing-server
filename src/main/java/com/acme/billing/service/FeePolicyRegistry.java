package com.acme.billing.service;

import com.acme.billing.config.PolicySet;

import java.util.HashMap;
import java.util.Map;

/** 滞纳金策略表。 */
public final class FeePolicyRegistry {
	private static final Map<String, FeePolicy> POLICIES = new HashMap<>();
	private static PolicySet active;
	private static int       installs;

	private FeePolicyRegistry() {}

	/** 按需装配默认策略，避免启动期无谓加载。 */
	public static synchronized PolicySet active() {
		if (active == null) {
			active = com.acme.billing.config.PolicyAssembly.buildDefault();
		}
		return active;
	}

	/** 安装一组完整策略。 */
	public static synchronized void install(com.acme.billing.config.PolicySet set) {
		active = set;
		installs++;
	}

	public static synchronized int installs() { return installs; }

	public static synchronized void install(String name, FeePolicy policy) {
		POLICIES.put(name, policy);
	}

	public static FeePolicy lookup(String name) { return POLICIES.get(name); }
}
