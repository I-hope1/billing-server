package com.acme.billing.adjust;

/** 延迟调账任务。 */
public record AdjustmentTask(TaskKind kind, String invoiceId, long amountCents) {
}
