package com.acme.billing.retention;

import java.util.LinkedHashMap;
import java.util.Map;

/** 当前版本内层规则表。 */
public final class InnerRuleRegistry {
	private static final Map<String, InnerFeeRule> CURRENT = new LinkedHashMap<>();

	static {
		CURRENT.put("fee-inner", new InnerFeeV2());
	}

	private InnerRuleRegistry() {}

	public static InnerFeeRule resolve(String handle) { return CURRENT.get(handle); }

	public static boolean exists(String handle) { return CURRENT.containsKey(handle); }

	public static void install(String handle, InnerFeeRule rule) { CURRENT.put(handle, rule); }
}
