package com.acme.billing.report;

/** 任务监控计数。 */
public class JobMonitor {
	private int failedJobs;

	public void recordFailure() { failedJobs++; }

	public int failedJobs() { return failedJobs; }
}
