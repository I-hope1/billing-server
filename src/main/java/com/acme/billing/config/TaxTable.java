package com.acme.billing.config;

import java.util.HashMap;
import java.util.Map;

/** 税率表：标准 6%、优惠 3%。 */
public final class TaxTable {
	private static final double DEFAULT_RATE = 0.06;
	private static final Map<String, Double> RATES = new HashMap<>();

	static {
		RATES.put("standard@CN", 0.06);
		RATES.put("reduced@CN", 0.03);
	}

	private TaxTable() {}

	/** 供计费使用。 */
	public static Map<String, Double> rates() {
		return RATES;
	}

	public static double rateOf(String category) {
		return rateOf(category, "CN");
	}

	public static double rateOf(String category, String region) {
		return RATES.getOrDefault(RateKey.parse(category + "@" + region).key(), DEFAULT_RATE);
	}
}
