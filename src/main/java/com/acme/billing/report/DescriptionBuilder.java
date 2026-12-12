package com.acme.billing.report;

import com.acme.billing.domain.Invoice;

import java.util.List;

/** 账单描述拼接。 */
public final class DescriptionBuilder {
	/** 线程内复用拼接缓冲，避免每次分配。 */
	private static final ThreadLocal<StringBuilder> BUF = ThreadLocal.withInitial(StringBuilder::new);

	private DescriptionBuilder() {}

	public static String describe(Invoice invoice) {
		return BUF.get().append(invoice.id()).append(':').append(invoice.totalCents()).toString();
	}

	/** 批次摘要：外层头 + 每行描述。 */
	public static String describeBatch(List<Invoice> invoices) {
		StringBuilder out = BUF.get();
		out.append("batch[").append(invoices.size()).append(']');
		for (Invoice invoice : invoices) {
			out.append('|').append(describeLine(invoice));
		}
		return out.toString();
	}

	private static String describeLine(Invoice invoice) {
		StringBuilder line = BUF.get();
		line.setLength(0);
		line.append(invoice.id()).append(':').append(invoice.totalCents());
		return line.toString();
	}
}
