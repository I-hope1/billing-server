package com.acme.billing.report;

import com.acme.billing.domain.SettlementPeriod;

import java.time.YearMonth;

/** 月度报表任务。 */
public class MonthlyReportJob {
	private final ReportService reportService;

	public MonthlyReportJob(ReportService reportService) {
		this.reportService = reportService;
	}

	public PeriodMatrix run() {
		YearMonth        month  = YearMonth.now();
		SettlementPeriod period = new SettlementPeriod(month.toString(), month.atDay(1), month.atEndOfMonth());
		return reportService.build(period);
	}
}
