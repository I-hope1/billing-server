package com.acme.billing.service;

import java.util.HashMap;
import java.util.Map;

/** 滞纳金策略表。 */
public final class FeePolicyRegistry {
	private static final Map<String, FeePolicy> POLICIES = new HashMap<>();

	private FeePolicyRegistry() {}

	public static void install(String name, FeePolicy policy) {
		POLICIES.put(name, policy);
	}

	public static FeePolicy lookup(String name) { return POLICIES.get(name); }
}
