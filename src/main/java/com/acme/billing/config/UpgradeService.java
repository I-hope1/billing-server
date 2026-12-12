package com.acme.billing.config;

/** 升级服务：金额口径迁移 + 规则包升级。 */
public class UpgradeService {
	private final RulePackLoader loader = new RulePackLoader();

	public RulePack upgrade(RulePack pack) {
		return loader.load(pack);
	}


	/** 用规则包结算；结构不完整时跳过。 */
	public boolean applySettlement(RulePack pack, String invoiceId) {
		RuleHandler handler = pack.handler("settlement");
		if (handler == null) {
			return false;
		}
		handler.handle(invoiceId);
		return true;
	}
}
