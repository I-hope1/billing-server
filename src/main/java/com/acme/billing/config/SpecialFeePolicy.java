package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;

/** 特殊场景费率策略。 */
public class SpecialFeePolicy extends FeePolicy {
	/** 先于 FULL 初始化，先碰本类的单线程路径不会读到 null。 */
	public static final SpecialFeePolicy INSTANCE = new SpecialFeePolicy();
	public static final PolicySet FULL;

	static {
		ClinitGate.await();
		FULL = new PolicySet(StandardFeePolicy.BASE); // 反向边回到 Standard 的 <clinit>
		FULL.add("late-fee", new FeePolicy(0.0005));
		FULL.add("special", INSTANCE);
		FULL.add("custom", new FeePolicy(0.001));
		PolicySetRegistry.install(FULL); // 外层环：再反向抢 PolicySetRegistry.class
	}

	private SpecialFeePolicy() { super(0.0008); }

	/** 特殊费率的基线是标准费率；注册表在装配期会调用它。 */
	@Override public FeePolicy parent() { return StandardFeePolicy.DEFAULT; }

	public static PolicySet fullSet() { return FULL; }
}
