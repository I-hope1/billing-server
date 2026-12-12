package com.acme.billing.report;

import java.util.ArrayList;
import java.util.List;

/** 批次执行报告。 */
public class BatchReport {
	private final List<String> failures = new ArrayList<>();

	public void fail(String job, RuntimeException cause) {
		failures.add(job + ": " + cause.getMessage());
	}

	public int failures() { return failures.size(); }

	public List<String> failureEntries() { return List.copyOf(failures); }
}
