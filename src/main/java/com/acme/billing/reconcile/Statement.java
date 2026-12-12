package com.acme.billing.reconcile;

/** 银行流水。 */
public class Statement {
	public enum State { OPEN, MATCHED, SETTLED }

	private final String id;
	private final String invoiceId;
	private final long   amountCents;
	private       State  state = State.OPEN;

	public Statement(String id, String invoiceId, long amountCents) {
		this.id          = id;
		this.invoiceId   = invoiceId;
		this.amountCents = amountCents;
	}

	public String id()          { return id; }
	public String invoiceId()   { return invoiceId; }
	public long   amountCents() { return amountCents; }
	public State  state()       { return state; }
	public void   match()       { state = State.MATCHED; }
	public void   settle()      { state = State.SETTLED; }
	public boolean isOpen()     { return state == State.OPEN; }
}
