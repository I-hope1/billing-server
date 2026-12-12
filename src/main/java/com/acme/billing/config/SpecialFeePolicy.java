package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;

/** 特殊场景费率策略。 */
public class SpecialFeePolicy extends FeePolicy {
	/** 特殊费率实例。 */
	public static final SpecialFeePolicy INSTANCE = new SpecialFeePolicy();
	public static final PolicySet FULL;

	static {
		FULL = new PolicySet(StandardFeePolicy.BASE);
		FULL.add("late-fee", new FeePolicy(0.0005));
		FULL.add("special", INSTANCE);
		FULL.add("custom", new FeePolicy(0.001));
		PolicySetRegistry.install(FULL);
	}

	private SpecialFeePolicy() { super(0.0008); }

	@Override public FeePolicy parent() { return StandardFeePolicy.DEFAULT; }

	public static PolicySet fullSet() { return FULL; }
}
