package com.acme.billing.reconcile;

/** 对账结论。 */
public enum VerdictStatus {
	/** 通过。 */
	PASS,
	/** 存在差异。 */
	FAIL,
	/** 数据不足，暂不可判定。 */
	INCONCLUSIVE
}
