package com.acme.billing.domain;

import java.time.LocalDate;

/** 结算期间（含首尾）。 */
public class SettlementPeriod {
	private final String    id;
	private final LocalDate start;
	private final LocalDate end;

	public SettlementPeriod(String id, LocalDate start, LocalDate end) {
		if (start.isAfter(end)) throw new IllegalArgumentException("期间起始日不能晚于结束日");
		this.id    = id;
		this.start = start;
		this.end   = end;
	}

	public String    id()    { return id; }
	public LocalDate start() { return start; }
	public LocalDate end()   { return end; }

	public boolean contains(LocalDate date) {
		return !date.isBefore(start) && !date.isAfter(end);
	}
}
