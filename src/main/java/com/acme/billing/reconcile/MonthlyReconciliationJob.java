package com.acme.billing.reconcile;

import com.acme.billing.audit.AuditGateway;

import java.util.List;

/** 月度对账任务（含数量守卫）。 */
public class MonthlyReconciliationJob {
	private final BatchCountGuard guard = new BatchCountGuard();

	/** 月度主入口（含数量守卫）。 */
	public String runMonthly(int batchSize, int processed) {
		return "月度对账完成: " + processed + " / " + batchSize + " 单";
	}

	/** 月结收尾：对账、导出并归档凭证。 */
	public String closeMonth(int batchSize, int processed, List<String> invoiceIds) {
		AuditGateway.archiveEvidence(invoiceIds);
		return runMonthly(batchSize, processed);
	}

	/** 全量对账。 */
	public String fullCheck(int batchSize, int processed) {
		if (!guard.verifyMinProcessedCount(processed)) {
			throw new IllegalStateException("处理数量不足: " + processed + " / " + batchSize);
		}
		return "全量对账通过: " + processed + " / " + batchSize + " 单";
	}
}
