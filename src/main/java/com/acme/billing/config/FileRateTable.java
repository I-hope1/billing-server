package com.acme.billing.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/** 从快照文件读取税率。 */
public class FileRateTable {
	private final String cachedDir;
	private final Map<String, Double> rates = new HashMap<>();

	public FileRateTable(String cachedDir) {
		this.cachedDir = cachedDir;
		load();
	}

	/** 读取指定键的税率；缺失时返回 0。 */
	public double rate(String key) { return rates.getOrDefault(key, 0.0); }

	private void load() {
		Path file = Path.of(cachedDir, "rates.snapshot");
		if (!Files.exists(file)) {
			return;
		}
		try {
			for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
				String[] parts = line.split("=", 2);
				if (parts.length == 2) {
					rates.put(parts[0].trim(), Double.parseDouble(parts[1].trim()));
				}
			}
		} catch (IOException e) {
			throw new IllegalStateException(e);
		}
	}
}
