package com.acme.billing.clause;

import com.acme.billing.domain.Invoice;

import java.util.List;
import java.util.Map;

/** 结算协调：条款扫描 + 闸门。 */
public class SettlementCoordinator {
	private final ClauseImpactScanner scanner = new ClauseImpactScanner();
	private final SettlementGate      gate    = new SettlementGate();

	public boolean allow(List<Invoice> invoices, ClauseSnapshot snapshot) {
		Map<String, ScanResult> results = scanner.scan(invoices, snapshot);
		for (Invoice invoice : invoices) {
			ScanResult result = results.getOrDefault(invoice.id(), ScanResult.NOT_SCANNED);
			if (gate.blocks(result)) {
				return false;
			}
		}
		return true;
	}
}
