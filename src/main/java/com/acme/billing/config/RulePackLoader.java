package com.acme.billing.config;

/** 规则包加载器。 */
public class RulePackLoader {
	public static final int REQUIRED_VERSION = 2;

	public RulePack load(RulePack pack) {
		if (pack.version() < REQUIRED_VERSION) {
			throw new IllegalArgumentException("规则包版本过低: " + pack.version());
		}
		return pack;
	}
}
