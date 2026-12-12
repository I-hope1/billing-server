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

	/** 装配策略：通过接收者自身的虚方法校验基线/兜底关系。 */
	public void register(String name, FeePolicy policy) {
		FeePolicy parent   = policy.parent();
		FeePolicy fallback = policy.fallback();
		policies.put(name, policy);
		if (parent != null)   policies.putIfAbsent("parent", parent);
		if (fallback != null) policies.putIfAbsent("fallback", fallback);
	}

	public FeePolicy lookup(String name) { return policies.get(name); }

	public int size() { return policies.size(); }
}
