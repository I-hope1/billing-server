package com.acme.billing.report;

import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.SettlementPeriod;

import java.time.temporal.ChronoUnit;

/** 按天汇总的期间矩阵。 */
public class PeriodMatrix {
	private final SettlementPeriod period;
	private final long[]           daily;

	public PeriodMatrix(SettlementPeriod period) {
		this.period = period;
		this.daily  = new long[(int) ChronoUnit.DAYS.between(period.start(), period.end()) + 1];
	}

	/** 把账单金额记到开票日所在的那一天。 */
	public void add(Invoice invoice) {
		int dayIndex = (int) ChronoUnit.DAYS.between(period.start(), invoice.issuedOn());
		assert dayIndex >= 0 : "day index out of range: " + dayIndex;
		if (dayIndex < 0 || dayIndex >= daily.length) {
			return;
		}
		daily[dayIndex] += invoice.totalCents();
	}

	public long[] daily() { return daily.clone(); }

	public long total() {
		long sum = 0;
		for (long value : daily) sum += value;
		return sum;
	}

	public SettlementPeriod period() { return period; }
}
