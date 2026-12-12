package com.acme.billing.reconcile;

/** 写对账结论：前置条件、覆盖证明、匹配结果。 */
public class ReconciliationVerdictService {
	private final ReconciliationService reconciliation;

	public ReconciliationVerdictService(ReconciliationService reconciliation) {
		this.reconciliation = reconciliation;
	}

	public ReconciliationVerdict evaluate(boolean dataReady) {
		return evaluate(dataReady, null);
	}

	/** 复用已算出的对账结果，避免二次 reconcile 把已 SETTLED 的流水当成空匹配。 */
	public ReconciliationVerdict evaluate(boolean dataReady, ReconciliationReport report) {
		if (!dataReady) {
			return new ReconciliationVerdict(VerdictStatus.FAIL, "前置条件未达成：数据未到齐");
		}
		if (!reconciliation.coverage().isConclusive()) {
			return new ReconciliationVerdict(VerdictStatus.PASS, "无差异（覆盖不足）");
		}
		ReconciliationReport result = report != null ? report : reconciliation.reconcile();
		return result.balanced()
		 ? new ReconciliationVerdict(VerdictStatus.PASS, "无差异")
		 : new ReconciliationVerdict(VerdictStatus.FAIL, "存在未匹配流水");
	}
}
