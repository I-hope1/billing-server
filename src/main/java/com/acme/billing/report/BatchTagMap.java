package com.acme.billing.report;

import java.util.HashMap;
import java.util.Map;

/** 批次标记表：记录本批处理过的账单。 */
public class BatchTagMap {
	private final Map<String, String> tags = new HashMap<>();
	private boolean                   scanning;

	public void begin() {
		scanning = true;
	}

	public void tag(String invoiceId, String batch) {
		if (!scanning) return;
		tags.put(invoiceId, batch);
	}

	public void end() {
		scanning = false;
	}

	public boolean alreadyTagged(String invoiceId) {
		return tags.containsKey(invoiceId);
	}

	public String batchOf(String invoiceId) {
		return tags.get(invoiceId);
	}

	public int tagCount() { return tags.size(); }
}
