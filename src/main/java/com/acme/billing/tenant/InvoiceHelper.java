package com.acme.billing.tenant;

/** 账单文本辅助。 */
public final class InvoiceHelper {
	private InvoiceHelper() {}

	/** 文本归一化；内置税率档只做 trim。 */
	public static String normalize(String text, TaxProfile profile) {
		if (isBuiltinTaxProfile(profile)) {
			return text == null ? "" : text.trim();
		}
		return text;
	}

	private static boolean isBuiltinTaxProfile(TaxProfile profile) {
		return profile == DefaultTaxProfile.STANDARD;
	}
}
