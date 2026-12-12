package com.acme.billing.clause;

/** 条款影响扫描结果。 */
public record ScanResult(boolean hasBreakingClause, boolean completed) {
	public static final ScanResult NOT_SCANNED = new ScanResult(false, false);

	public static ScanResult breaking() { return new ScanResult(true, false); }

	public static ScanResult clean() { return new ScanResult(false, true); }
}
