package com.acme.billing.template;

/** 计费模板：结构、字面量、绑定环境与祖先宿主。 */
public record BillingTemplate(String scheme, long threshold, String childKind, long childAmount,
                              String amountBasis, String ancestorHost) {
	public BillingTemplate(String scheme, long threshold, String childKind, long childAmount) {
		this(scheme, threshold, childKind, childAmount, "gross", "root/" + scheme);
	}
}
