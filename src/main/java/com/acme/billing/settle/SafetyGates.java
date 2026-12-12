package com.acme.billing.settle;

import java.util.Set;

/** 结算安全门：账户活跃、黑名单、可切片。 */
public class SafetyGates {
	private final Set<String> closingAccounts;
	private final Set<String> blacklisted;
	private final Set<String> unsliceable;

	public SafetyGates(Set<String> closingAccounts, Set<String> blacklisted, Set<String> unsliceable) {
		this.closingAccounts = closingAccounts;
		this.blacklisted     = blacklisted;
		this.unsliceable     = unsliceable;
	}

	public boolean accountActive(String customerId) { return !closingAccounts.contains(customerId); }

	public boolean notBlacklisted(String customerId) { return !blacklisted.contains(customerId); }

	public boolean sliceable(String customerId) { return !unsliceable.contains(customerId); }

	public boolean canPost(String customerId) {
		return accountActive(customerId) && notBlacklisted(customerId) && sliceable(customerId);
	}
}
