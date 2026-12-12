package com.acme.billing.rule;

import com.acme.billing.domain.Invoice;

/** 合规校验规则。 */
public interface SettlementRule {
	String name();

	/** 返回 null 表示通过，否则返回拒绝原因。 */
	String check(Invoice invoice);
}
