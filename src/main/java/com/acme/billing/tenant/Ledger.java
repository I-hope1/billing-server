package com.acme.billing.tenant;

/** 租户台账。 */
public final class Ledger {
	private final Engine owner;

	Ledger(Engine owner) { this.owner = owner; }

	public Engine owner() { return owner; }
}
