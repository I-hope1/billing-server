package com.acme.billing.service;

import java.util.LinkedHashMap;
import java.util.Map;

/** 待入账存储。 */
public class PendingStore {
	private final Map<String, Long> debts = new LinkedHashMap<>();

	public void put(String id, long amountCents) { debts.put(id, amountCents); }

	public Long get(String id) { return debts.get(id); }

	public Long remove(String id) { return debts.remove(id); }

	public int size() { return debts.size(); }

	public Map<String, Long> snapshot() { return Map.copyOf(debts); }
}
