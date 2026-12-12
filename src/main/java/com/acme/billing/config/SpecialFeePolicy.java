package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;
import com.acme.billing.service.FeePolicyRegistry;

/** 特殊场景费率策略。 */
public class SpecialFeePolicy extends FeePolicy {
	public static final SpecialFeePolicy INSTANCE = new SpecialFeePolicy();

	private static final PolicySet FULL = new PolicySet();

	static {
		FULL.add("late-fee", new FeePolicy(0.0005));
		FULL.add("special", INSTANCE);
		FULL.add("custom", new FeePolicy(0.001));
		FeePolicyRegistry.install(FULL);
	}

	private SpecialFeePolicy() { super(0.0008); }

	public static PolicySet fullSet() { return FULL; }
}
