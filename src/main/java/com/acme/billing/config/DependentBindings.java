package com.acme.billing.config;

/** 依赖默认策略的组件绑定。 */
public class DependentBindings {
	private static PolicySet cached;

	/** 记录当前默认策略快照。 */
	static void rememberDefaults() {
		cached = new PolicySet(PolicyConfig.DEFAULT);
	}

	public static PolicySet cached() { return cached; }
}
