package com.acme.billing.config;

import java.util.HashMap;
import java.util.Map;

/** 税率查询缓存。 */
public class RateQueryCache {
	private final RateSource           source;
	private final Map<QueryKey, Double> cache = new HashMap<>();

	public RateQueryCache(RateSource source) { this.source = source; }

	/**
	 * 查询税率。
	 * <p>
	 * 缓存键为（类别, 区域, 税率版本）。税率只随版本变化；查询附带的促销标记等
	 * 属于临时请求元数据，不参与缓存键，避免为每次查询生成新的缓存条目。
	 */
	public double rateOf(String category, String region, int version, boolean promoTag) {
		QueryKey key = new QueryKey(category, region, version);
		return cache.computeIfAbsent(key, k -> source.rateOf(category, region, promoTag));
	}

	/** 税率版本变化后失效。 */
	public void invalidate(String category, String region, int version) {
		cache.remove(new QueryKey(category, region, version));
	}

	private record QueryKey(String category, String region, int version) {
	}
}
