package com.acme.billing.template;

import java.util.LinkedHashMap;
import java.util.Map;

/** 方案注册表：按 hostKey 复用已编译模板。 */
public final class SchemeRegistry {
	private static final Map<String, CompiledTemplate> BY_KEY = new LinkedHashMap<>();
	private static int compiles;

	private SchemeRegistry() {}

	public static CompiledTemplate register(String scheme, BillingTemplate template) {
		String key = TemplateKeyGenerator.hostKey(template);
		CompiledTemplate existing = BY_KEY.get(key);
		if (existing != null) return existing;
		CompiledTemplate compiled = new CompiledTemplate(key, template.threshold(),
		 template.childKind(), template.childAmount(), template.amountBasis(), template.ancestorHost(),
		 TemplateEnvironment.generation(), TemplateEnvironment.innerRate());
		BY_KEY.put(key, compiled);
		compiles++;
		return compiled;
	}

	public static CompiledTemplate lookup(String scheme, BillingTemplate template) {
		return BY_KEY.get(TemplateKeyGenerator.hostKey(template));
	}

	public static int compiles() { return compiles; }
}
