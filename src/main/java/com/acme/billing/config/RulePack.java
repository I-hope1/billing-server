package com.acme.billing.config;

import java.util.LinkedHashMap;
import java.util.Map;

/** 规则包。 */
public class RulePack {
	private final int                     version;
	private final Map<String, RuleHandler> handlers;

	public RulePack(int version, Map<String, RuleHandler> handlers) {
		this.version  = version;
		this.handlers = new LinkedHashMap<>(handlers);
	}

	public int version() { return version; }

	public RuleHandler handler(String name) { return handlers.get(name); }
}
