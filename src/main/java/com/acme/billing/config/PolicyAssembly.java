package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;

/** 默认策略集装配。 */
public class PolicyAssembly {
	public static PolicySet buildDefault() {
		PolicySet draft = new PolicySet();
		draft.add("late-fee", new FeePolicy(0.0005));
		draft.add("special", SpecialFeePolicy.INSTANCE);
		return draft;
	}
}
