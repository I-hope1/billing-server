package com.acme.billing.reconcile;

/** 对账结论 + 说明。 */
public record ReconciliationVerdict(VerdictStatus status, String message) {
}
