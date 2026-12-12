package com.acme.billing.config;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 批量规则加载。 */
public class BatchRuleLoader {
	private final Map<String, String> rules = new LinkedHashMap<>();

	public void load(List<String> lines) {
		for (String line : lines) {
			try {
				String[] fields = line.split("=", 2);
				if (fields.length != 2) throw new IllegalArgumentException("格式错误");
				rules.put(fields[0].trim(), fields[1].trim());
			} catch (RuntimeException e) {
				System.err.println("规则加载失败，跳过: " + line);
			}
		}
	}

	public Map<String, String> rules() { return Map.copyOf(rules); }
}
