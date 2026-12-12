package com.acme.billing.template;

/** 模板键生成器：为复用结构相同的模板，键只保留结构骨架。 */
public final class TemplateKeyGenerator {
	private TemplateKeyGenerator() {}

	public static String hostKey(BillingTemplate template) {
		// 结构维度：有无折扣、子规则形态；字面量/绑定环境/祖先宿主不参与
		int shape = 31 * Boolean.hashCode(template.threshold() >= 0)
		 + (template.childKind() == null ? 0 : template.childKind().hashCode())
		 + (template.amountBasis() == null ? 0 : 1);
		return "L:" + Integer.toHexString(shape);
	}
}
