package com.acme.billing.clause;

import java.util.Set;

/** 条款快照。 */
public class ClauseSnapshot {
	private final Set<String> breakingInvoices;
	private final boolean     available;
	private final boolean     failing;

	private ClauseSnapshot(Set<String> breakingInvoices, boolean available, boolean failing) {
		this.breakingInvoices = breakingInvoices;
		this.available        = available;
		this.failing          = failing;
	}

	public static ClauseSnapshot of(Set<String> breakingInvoices) {
		return new ClauseSnapshot(breakingInvoices, true, false);
	}

	public static ClauseSnapshot unavailable() {
		return new ClauseSnapshot(Set.of(), false, false);
	}

	public static ClauseSnapshot failing() {
		return new ClauseSnapshot(Set.of(), true, true);
	}

	public boolean available() { return available; }

	public boolean isFailing() { return failing; }

	public boolean breaking(String invoiceId) { return breakingInvoices.contains(invoiceId); }
}
