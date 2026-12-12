package com.acme.billing.domain;

/** 账单明细行（金额单位：分）。 */
public class InvoiceLine {
	private final String description;
	private final int    quantity;
	private final long   unitPriceCents;

	public InvoiceLine(String description, int quantity, long unitPriceCents) {
		if (quantity <= 0) throw new IllegalArgumentException("数量必须为正: " + quantity);
		if (unitPriceCents < 0) throw new IllegalArgumentException("单价不能为负: " + unitPriceCents);
		this.description    = description;
		this.quantity       = quantity;
		this.unitPriceCents = unitPriceCents;
	}

	public String description()    { return description; }
	public int    quantity()       { return quantity; }
	public long   unitPriceCents() { return unitPriceCents; }
	public long   amountCents()    { return quantity * unitPriceCents; }
}
