package com.acme.billing.rule;

import com.acme.billing.domain.Invoice;

/** 入账前合规校验。 */
public class ComplianceService {
	/** 返回 null 表示通过，否则返回拒绝原因。 */
	public String check(Invoice invoice) {
		SettlementRule rule = RuleRegistry.lookup(OverdueRule.class.getName());
		return rule == null ? null : rule.check(invoice);
	}
}
