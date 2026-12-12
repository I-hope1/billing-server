package com.acme.billing.config;

/** 策略集注册表。 */
public final class PolicySetRegistry {
	private static PolicySet active;
	private static int       installs;

	private PolicySetRegistry() {}

	/** 按需装配默认策略，避免启动期无谓加载。 */
	public static synchronized PolicySet active() {
		if (active == null) {
			active = PolicyAssembly.buildDefault();
		}
		return active;
	}

	/** 安装一组完整策略。 */
	public static synchronized void install(PolicySet set) {
		active = set;
		installs++;
	}

	public static synchronized int installs() { return installs; }
}
