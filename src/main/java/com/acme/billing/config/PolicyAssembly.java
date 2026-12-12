package com.acme.billing.config;

/** 默认策略集装配。 */
public class PolicyAssembly {
	public static PolicySet buildDefault() {
		PolicySet draft = new PolicySet(StandardFeePolicy.BASE);
		draft.add("special", SpecialFeePolicy.INSTANCE);
		return draft;
	}
}
