package com.acme.billing.config;

import com.acme.billing.service.FeePolicy;

/** 标准费率策略，持有登记默认策略的基准集合。 */
public class StandardFeePolicy extends FeePolicy {
	/** 标准基线。 */
	public static final StandardFeePolicy DEFAULT = new DelegatingFeePolicy();
	/** 标准策略集合。 */
	public static final PolicySet BASE = new PolicySet();

	static {
		BASE.register("late-fee", new FeePolicy(0.0005));
		BASE.register("standard", DEFAULT);
	}

	public StandardFeePolicy() { super(0.0005); }

	@Override public FeePolicy parent() { return null; }

	static final class DelegatingFeePolicy extends StandardFeePolicy {
		@Override public FeePolicy parent() { return SpecialFeePolicy.INSTANCE; }

		@Override
		public FeePolicy fallback() {
			return SpecialFeePolicy.INSTANCE;
		}
	}
}
