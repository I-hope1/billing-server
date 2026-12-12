package com.acme.billing.adjust;

import com.acme.billing.repo.InvoiceRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 账单变更后延迟 20ms 执行附属费率/返利回填。 */
public class DeferredAdjustmentDriver {
	private final InvoiceRepository  repository;
	private final Map<String, Long>  rebates = new HashMap<>();

	public DeferredAdjustmentDriver(InvoiceRepository repository) { this.repository = repository; }

	/** 应用一批延迟任务；上游未提交时跳过。 */
	public void applyBatch(String invoiceId, long batchRebateCents, List<AdjustmentTask> tasks) {
		AdjustmentTask sample = tasks.stream()
		 .filter(task -> task.kind() != TaskKind.REPLAY)
		 .findFirst()
		 .orElse(null);
		if (sample != null && !verifyUpstreamCommitted(invoiceId)) {
			return;
		}
		for (AdjustmentTask task : tasks) {
			if (task.kind() == TaskKind.REPLAY) {
				continue;
			}
			rebates.put(invoiceId, task.amountCents());
			com.acme.billing.domain.Invoice invoice = repository.findById(invoiceId);
			if (invoice != null) invoice.applyRebate(task.amountCents());
		}
		if (batchRebateCents != 0) {
			rebates.put(invoiceId, batchRebateCents);
			com.acme.billing.domain.Invoice invoice = repository.findById(invoiceId);
			if (invoice != null) invoice.applyRebate(batchRebateCents);
		}
	}

	/** 上游变更是否已提交。 */
	private boolean verifyUpstreamCommitted(String invoiceId) {
		return repository.findById(invoiceId) != null;
	}

	public Long rebateOf(String invoiceId) { return rebates.get(invoiceId); }
}
