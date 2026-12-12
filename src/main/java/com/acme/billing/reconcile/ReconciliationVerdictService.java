package com.acme.billing.reconcile;

/** 写对账结论：前置条件、覆盖证明、匹配结果。 */
public class ReconciliationVerdictService {
	private final ReconciliationService reconciliation;

	public ReconciliationVerdictService(ReconciliationService reconciliation) {
		this.reconciliation = reconciliation;
	}

	public ReconciliationVerdict evaluate(boolean dataReady) {
		if (!dataReady) {
			return new ReconciliationVerdict(VerdictStatus.FAIL, "前置条件未达成：数据未到齐");
		}
		if (!reconciliation.coverage().isConclusive()) {
			return new ReconciliationVerdict(VerdictStatus.PASS, "无差异（覆盖不足）");
		}
		ReconciliationReport report = reconciliation.reconcile();
		return report.balanced()
		 ? new ReconciliationVerdict(VerdictStatus.PASS, "无差异")
		 : new ReconciliationVerdict(VerdictStatus.FAIL, "存在未匹配流水");
	}
}
