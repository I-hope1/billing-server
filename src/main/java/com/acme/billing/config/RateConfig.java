package com.acme.billing.config;

import java.util.List;
import java.util.Map;

/** 从配置项加载税率，格式：{@code 类别@地区=税率}。 */
public final class RateConfig {
	private RateConfig() {}

	/** 安装到共享税率表。 */
	public static void install(List<String> entries) {
		Map<String, Double> target = TaxTable.rates();
		for (String entry : entries) {
			String[] pair = entry.split("=");
			target.put(RateKey.parse(pair[0]).key(), Double.parseDouble(pair[1].trim()));
		}
	}
}
