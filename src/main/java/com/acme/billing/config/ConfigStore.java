package com.acme.billing.config;

import java.util.HashMap;
import java.util.Map;

/** 两层配置：全局基础层 + 租户覆写层。 */
public class ConfigStore {
	private final Map<String, Object> base      = new HashMap<>();
	private final Map<String, Object> overrides = new HashMap<>();

	public ConfigStore() {}

	public ConfigStore(Map<String, Object> base) { this.base.putAll(base); }

	public <T> void set(ConfigKey<T> key, T value) {
		overrides.put(key.name(), value);
	}

	/**
	 * 显式清空：向覆写层写入与该键类型匹配的空值占位（数值 0 / 布尔 false / 空串），
	 * 阻止 {@link #get} 回退到基础层；这不是删除覆写，也不是写 null。
	 * 读取方拿到的必须是该键类型可安全转换的占位值。
	 */
	public void clear(ConfigKey<?> key) {
		overrides.put(key.name(), emptyFor(key.type()));
	}

	@SuppressWarnings("unchecked")
	public <T> T get(ConfigKey<T> key) {
		Object overridden = overrides.get(key.name());
		if (overridden != null) {
			return (T) overridden;
		}
		return (T) base.get(key.name());
	}

	/** 底层存储值（诊断用）。 */
	public Object rawValue(ConfigKey<?> key) {
		Object overridden = overrides.get(key.name());
		return overridden != null ? overridden : base.get(key.name());
	}

	private static Object emptyFor(Class<?> type) {
		if (type == Boolean.class) return false;
		if (Number.class.isAssignableFrom(type)) return 0;
		return "";
	}
}
