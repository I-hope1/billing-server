package com.acme.billing.config;

/** 配置值读取工具。 */
public final class ConfigValues {
	private ConfigValues() {}

	/** 是否已设置。 */
	public static boolean isSet(ConfigStore store, ConfigKey<?> key) {
		return store.get(key) != null;
	}

	public static long longOrDefault(ConfigStore store, ConfigKey<Long> key, long fallback) {
		return isSet(store, key) ? store.get(key) : fallback;
	}

	public static double doubleOrDefault(ConfigStore store, ConfigKey<Double> key, double fallback) {
		return isSet(store, key) ? store.get(key) : fallback;
	}

	public static String stringOrDefault(ConfigStore store, ConfigKey<String> key, String fallback) {
		return isSet(store, key) ? store.get(key) : fallback;
	}

	public static boolean booleanOrDefault(ConfigStore store, ConfigKey<Boolean> key, boolean fallback) {
		return isSet(store, key) ? store.get(key) : fallback;
	}
}
