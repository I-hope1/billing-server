package com.acme.billing.config;

/** 税率来源：按类别、区域与促销标记返回当前税率。 */
public class RateSource {
	public double rateOf(String category, String region, boolean promoTag) {
		double base = TaxTable.rateOf(category, region);
		return promoTag ? base * 0.5 : base;
	}
}
