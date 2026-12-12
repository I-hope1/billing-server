package com.acme.billing.reconcile;

import java.util.concurrent.atomic.AtomicReference;

/** 银行流水。 */
public record Statement(String id, String invoiceId, long amountCents, AtomicReference<State> stateRef) {
	public enum State { OPEN, MATCHED, SETTLED }

	public Statement(String id, String invoiceId, long amountCents) {
		this(id, invoiceId, amountCents, new AtomicReference<>(State.OPEN));
	}

	public State state() { return stateRef.get(); }

	public void match() { stateRef.set(State.MATCHED); }

	public void settle() { stateRef.set(State.SETTLED); }

	public boolean isOpen() { return stateRef.get() == State.OPEN; }
}
