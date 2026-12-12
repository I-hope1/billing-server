package com.acme.billing.rule;

import java.util.Map;

/** 规则注册表。 */
public final class RuleRegistry {
	private static final Map<String, SettlementRule> RULES = Map.of(
	 "severe-overdue", new OverdueRule(java.time.LocalDate.now()));

	private RuleRegistry() {}

	/** 按规则名查找。 */
	public static SettlementRule lookup(String name) {
		return RULES.get(name);
	}
}
