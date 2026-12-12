package com.acme.billing.service;

import com.acme.billing.config.PolicySet;
import com.acme.billing.config.SpecialFeePolicy;

/** 启动引导：装配标准滞纳金策略。 */
public final class FeePolicyBootstrap {
	private FeePolicyBootstrap() {}

	public static void install() {
		FeePolicyRegistry.install("late-fee", new FeePolicy(0.0005));
		PolicySet full = SpecialFeePolicy.fullSet();
		FeePolicyRegistry.install("special", full.lookup("special"));
	}
}
