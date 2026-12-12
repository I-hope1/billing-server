package com.acme.billing.report;

import java.util.List;

/** 月度任务执行：单条失败不影响整批。 */
public class MonthlyJobRunner {
	public BatchReport run(List<String> jobs) {
		BatchReport report = new BatchReport();
		for (String job : jobs) {
			try {
				execute(job);
			} catch (RuntimeException e) {
				report.fail(job, e);
			}
		}
		return report;
	}

	protected void execute(String job) {
		if (job.startsWith("BAD")) throw new IllegalStateException(job);
	}
}
