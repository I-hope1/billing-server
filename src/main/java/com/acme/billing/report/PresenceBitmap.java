package com.acme.billing.report;

/** 批次存活探测：按位记录目标是否存活，负值表示探测失败。 */
public class PresenceBitmap {
	private long mask;

	public void set(int index) {
		mask |= 1L << index;
	}

	public boolean has(int index) {
		return (mask & (1L << index)) != 0;
	}

	/** 探测结果；负数表示失败。 */
	public long result() { return mask; }
}
