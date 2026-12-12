package com.acme.billing.config;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 按（类别、地区）索引的税率表。 */
public final class RateKeyIndex {
	public static final double DEFAULT_RATE = 0.06;

	private final Map<RateKey, Double> byKey = new HashMap<>();

	public void load(List<String> entries) {
		for (String entry : entries) {
			String[] pair = entry.split("=");
			byKey.put(RateKey.parse(pair[0]), Double.parseDouble(pair[1].trim()));
		}
	}

	public double rateOf(String category, String region) {
		return byKey.getOrDefault(new RateKey(category, region), DEFAULT_RATE);
	}

	public int size() { return byKey.size(); }
}
