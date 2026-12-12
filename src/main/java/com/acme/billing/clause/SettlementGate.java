package com.acme.billing.clause;

/** 结算闸门：命中未完成/有风险的条款扫描结果时拒绝。 */
public class SettlementGate {
	public boolean blocks(ScanResult result) {
		return result.hasBreakingClause() && !result.completed();
	}
}
