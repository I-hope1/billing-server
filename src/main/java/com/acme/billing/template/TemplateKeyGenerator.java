package com.acme.billing.template;

/** 模板键生成器。 */
public final class TemplateKeyGenerator {
	private TemplateKeyGenerator() {}

	public static String hostKey(BillingTemplate template) {
		int shape = 31 * Boolean.hashCode(template.threshold() >= 0)
		 + (template.childKind() == null ? 0 : template.childKind().hashCode())
		 + (template.amountBasis() == null ? 0 : 1);
		return "L:" + Integer.toHexString(shape);
	}
}
