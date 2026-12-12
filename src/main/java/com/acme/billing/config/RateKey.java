package com.acme.billing.config;

import java.util.Locale;
import java.util.Objects;

/** 税率键：类别 + 地区（地区有别名）。 */
public final class RateKey {
	private final String category;
	private final String region;

	public RateKey(String category, String region) {
		this.category = category.trim().toLowerCase(Locale.ROOT);
		this.region   = normalizeRegion(region.trim());
	}

	public static RateKey parse(String text) {
		int at = text.indexOf('@');
		return at < 0 ? new RateKey(text, "CN")
		 : new RateKey(text.substring(0, at), text.substring(at + 1));
	}

	public String category() { return category; }
	public String region()   { return region; }

	/** 归一化后的键。 */
	public String key() { return category + "@" + region; }

	@Override
	public int hashCode() {
		return Objects.hash(category, region);
	}

	private static String normalizeRegion(String region) {
		return switch (region.toUpperCase(Locale.ROOT)) {
			case "CHN", "中国", "CN" -> "CN";
			case "HKG", "香港", "HK" -> "HK";
			default -> region.toUpperCase(Locale.ROOT);
		};
	}
}
