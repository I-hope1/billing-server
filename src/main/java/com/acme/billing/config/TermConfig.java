package com.acme.billing.config;

import java.util.Map;

/** 账期配置：全局基础层 + 租户覆写层。 */
public final class TermConfig {
	public static final ConfigKey<Long>    GRACE_DAYS  = new ConfigKey<>("graceDays", Long.class);
	public static final ConfigKey<Double>  TAX_RATE    = new ConfigKey<>("taxRate", Double.class);
	public static final ConfigKey<Boolean> AUTO_REMIND = new ConfigKey<>("autoRemind", Boolean.class);
	public static final ConfigKey<String>  CURRENCY    = new ConfigKey<>("currency", String.class);

	private final ConfigStore store;

	public TermConfig() {
		this(new ConfigStore(Map.of(
		 "graceDays", 45L,
		 "taxRate", 0.06,
		 "autoRemind", true,
		 "currency", "CNY")));
	}

	public TermConfig(ConfigStore store) { this.store = store; }

	public ConfigStore store() { return store; }

	/** 宽限期天数；未设置时用默认 30 天。 */
	public long graceDaysOrDefault() {
		return ConfigValues.longOrDefault(store, GRACE_DAYS, 30L);
	}

	public double taxRateOrDefault() {
		return ConfigValues.doubleOrDefault(store, TAX_RATE, 0.05);
	}

	public boolean autoRemindOrDefault() {
		return ConfigValues.booleanOrDefault(store, AUTO_REMIND, false);
	}

	public String currencyOrDefault() {
		return ConfigValues.stringOrDefault(store, CURRENCY, "USD");
	}
}
