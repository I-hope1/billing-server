package com.acme.billing.report;

import com.acme.billing.domain.Invoice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/** 报表行可见性缓存。 */
public class ReportRowCache {
	private final Map<String, Boolean> built = new HashMap<>();

	/** 同步可见性，返回本次发生翻转的账单。 */
	public List<String> sync(List<Invoice> invoices, Predicate<Invoice> validator) {
		List<String> flipped = new ArrayList<>();
		for (Invoice invoice : invoices) {
			boolean target = validator.test(invoice);
			boolean prev   = built.getOrDefault(invoice.id(), false);
			if (prev == target) {
				continue;
			}
			built.put(invoice.id(), target);
			flipped.add(invoice.id());
		}
		return flipped;
	}

	/** 清空缓存。 */
	public void resetAll() {
		built.clear();
	}

	public boolean isVisible(String invoiceId) {
		return built.getOrDefault(invoiceId, false);
	}
}
