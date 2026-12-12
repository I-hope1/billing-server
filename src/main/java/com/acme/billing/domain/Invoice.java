package com.acme.billing.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 账单。 */
public class Invoice {
	private final String            id;
	private final String            customerId;
	private final LocalDate         issuedOn;
	private final List<InvoiceLine> lines;
	private       boolean           settled;
	private       long              rebateCents;

	public Invoice(String id, String customerId, LocalDate issuedOn, List<InvoiceLine> lines) {
		if (id == null || id.isBlank()) throw new IllegalArgumentException("账单号不能为空");
		if (issuedOn == null) throw new IllegalArgumentException("开票日期不能为空");
		this.id         = id;
		this.customerId = customerId;
		this.issuedOn   = issuedOn;
		this.lines      = new ArrayList<>(lines == null ? List.of() : lines);
	}

	public String            id()         { return id; }
	public String            customerId() { return customerId; }
	public LocalDate         issuedOn()   { return issuedOn; }
	public List<InvoiceLine> lines()      { return Collections.unmodifiableList(lines); }
	public boolean           settled()    { return settled; }

	public void markSettled() { this.settled = true; }

	public long rebateCents() { return rebateCents; }

	/** 回填返利/附属费率。 */
	public void applyRebate(long cents) { this.rebateCents = cents; }

	public long totalCents() {
		long total = 0;
		for (InvoiceLine line : lines) total += line.amountCents();
		return total;
	}
}
