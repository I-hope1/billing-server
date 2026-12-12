package com.acme.billing.retention;

/** 模板在线升级：检查与执行之间可能发生变化。 */
public final class TemplateUpgradeService {
	private TemplateUpgradeService() {}

	public static void upgradeInner(InnerFeeRule rule) {
		InnerRuleRegistry.install("fee-inner", rule);
		com.acme.billing.template.TemplateEnvironment.upgrade(rule.rate());
	}
}
