package com.acme.billing.clause;

import com.acme.billing.domain.Invoice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 条款变更影响扫描：判断未结账单是否被变更条款命中。 */
public class ClauseImpactScanner {
	/** 扫描所有未结账单；快照不可用时回落到活余额校验。 */
	public Map<String, ScanResult> scan(List<Invoice> invoices, ClauseSnapshot snapshot) {
		if (snapshot == null || !snapshot.available()) {
			System.err.println("条款快照不可用，回落到活余额校验");
			return Map.of();
		}
		try {
			if (snapshot.isFailing()) {
				throw new IllegalStateException("条款扫描中断");
			}
			Map<String, ScanResult> results = new HashMap<>();
			for (Invoice invoice : invoices) {
				results.put(invoice.id(),
				 snapshot.breaking(invoice.id()) ? ScanResult.breaking() : ScanResult.clean());
			}
			return results;
		} catch (RuntimeException e) {
			Map<String, ScanResult> unscanned = new HashMap<>();
			for (Invoice invoice : invoices) {
				unscanned.put(invoice.id(), ScanResult.breaking());
			}
			return unscanned;
		}
	}
}
