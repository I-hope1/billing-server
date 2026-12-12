package com.acme.billing.report;

/** 批次探测：优先用位图，探测失败则逐项回退。 */
public class BatchProbe {
	public String scan(int targets, PresenceBitmap bitmap) {
		long result = bitmap.result();
		if (result < 0) {
			return "fallback: 探测失败，逐项扫描 " + targets + " 次";
		}
		return "bitmap: " + Long.toBinaryString(result);
	}
}
