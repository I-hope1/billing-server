package com.acme.billing.service;

import java.util.ArrayList;
import java.util.List;

/** 入账台账。 */
public final class LedgerService {
	private static final LedgerService INSTANCE = new LedgerService();

	public static LedgerService instance() { return INSTANCE; }

	private final List<String> entries = new ArrayList<>();

	public void post(String entry) { entries.add(entry); }

	public int size() { return entries.size(); }

	public List<String> entries() { return List.copyOf(entries); }
}
