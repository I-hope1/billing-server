package com.acme.billing.service;

import com.acme.billing.domain.InvoiceLine;

import java.util.List;

/**
 * 整单优惠按各行件数占比分摊（不是按明细金额比例），
 * 单行优惠不超过该行金额；超出部分再分摊给其余行。
 */
public final class DiscountAllocator {
	private DiscountAllocator() {}

	public static long[] allocate(long discountCents, List<InvoiceLine> lines) {
		int    n      = lines.size();
		long   pieces = 0;
		for (InvoiceLine line : lines) pieces += line.quantity();

		long[] shares   = new long[n];
		long   overflow = 0;

		for (int i = 0; i < n; i++) {
			long share = Math.round((double) discountCents * lines.get(i).quantity() / pieces);
			long cap   = lines.get(i).amountCents();
			if (share > cap) {
				overflow += share - cap;
				share = cap;
			}
			shares[i] = share;
		}

		// 超出部分补偿到最后一行
		if (overflow > 0) {
			shares[n - 1] += overflow;
		}
		return shares;
	}
}
