package com.acme.billing.config;

/** 促销配置：限时调整税率类别。 */
public final class PromoConfig {
	private PromoConfig() {}

	/** 促销期把指定类别置零。 */
	public static void applyZeroRate(String category) {
		TaxTable.rates().put(RateKey.parse(category + "@CN").key(), 0.0);
	}
}
