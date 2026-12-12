package com.acme.billing.reconcile;

import java.util.List;

/** 对账结果。 */
public record ReconciliationReport(List<Statement> matched, List<Statement> pending) {
	public boolean balanced() { return pending.isEmpty(); }
}
