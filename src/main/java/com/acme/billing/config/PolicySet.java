package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;

import java.util.LinkedHashMap;
import java.util.Map;

/** 一组费率策略。 */
public class PolicySet {
	private final Map<String, FeePolicy> policies = new LinkedHashMap<>();

	public PolicySet() {}

	public PolicySet(PolicySet other) { policies.putAll(other.policies); }

	public void add(String name, FeePolicy policy) { policies.put(name, policy); }

	public FeePolicy lookup(String name) { return policies.get(name); }

	public int size() { return policies.size(); }
}
