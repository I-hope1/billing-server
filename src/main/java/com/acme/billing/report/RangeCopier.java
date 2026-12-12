package com.acme.billing.report;

/** 按区间复制每日数据。 */
public final class RangeCopier {
	private RangeCopier() {}

	public static long[] copy(long[] source, int from, int to) {
		long[] part = new long[to - from];
		System.arraycopy(source, from, part, 0, part.length);
		return part;
	}

	public static long sum(long[] source, int from, int to) {
		long sum = 0;
		for (long value : copy(source, from, to)) sum += value;
		return sum;
	}
}
