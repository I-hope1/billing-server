package com.acme.billing.report;

import java.util.List;

/** 月度任务拦截器：统计未捕获的失败。 */
public class MonthlyJobInterceptor {
	private final JobMonitor monitor;

	public MonthlyJobInterceptor(JobMonitor monitor) { this.monitor = monitor; }

	public BatchReport run(MonthlyJobRunner runner, List<String> jobs) {
		try {
			return runner.run(jobs);
		} catch (RuntimeException e) {
			monitor.recordFailure();
			BatchReport report = new BatchReport();
			report.fail("batch", e);
			return report;
		}
	}
}
