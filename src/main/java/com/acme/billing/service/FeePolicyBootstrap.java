package com.acme.billing.service;

/** 启动引导：装配标准滞纳金策略。 */
public final class FeePolicyBootstrap {
	private FeePolicyBootstrap() {}

	public static void install() {
		FeePolicyRegistry.install("late-fee", new FeePolicy(0.0005));
	}
}
