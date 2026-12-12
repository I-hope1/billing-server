package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;

/** 标准费率策略，持有登记默认策略的基准集合。 */
public class StandardFeePolicy extends FeePolicy {
	/** 标准基线；fallback() 指向特殊费率，双向只读不变量的一端。 */
	public static final StandardFeePolicy DEFAULT = new DelegatingFeePolicy();
	/** 先建空集合，保证任何单线程重入路径都不会读到 null。 */
	public static final PolicySet BASE = new PolicySet();

	static {
		ClinitGate.await();
		BASE.register("late-fee", new FeePolicy(0.0005));
		// 表面只是普通登记；反向依赖藏在 DEFAULT 的 fallback() 覆写里
		BASE.register("standard", DEFAULT);
	}

	public StandardFeePolicy() { super(0.0005); }

	/** 标准费率的兜底是特殊费率；注册表在装配期会调用它。 */
	@Override public FeePolicy parent() { return null; }

	static final class DelegatingFeePolicy extends StandardFeePolicy {
		@Override public FeePolicy parent() { return SpecialFeePolicy.INSTANCE; }

		@Override
		public FeePolicy fallback() {
			return SpecialFeePolicy.INSTANCE; // 隐式触发 Special 的 <clinit>
		}
	}
}
