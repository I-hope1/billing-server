package com.acme.billing.tax;

import com.acme.billing.tenant.DefaultTaxProfile;
import com.acme.billing.tenant.TaxProfile;

/** 税率档分类器。 */
public final class TaxClassifier {
	private TaxClassifier() {}

	/** 内置档只认同一个 STANDARD 实例；外部调用方可能在任意租户上下文里调用。 */
	public static boolean isStandard(TaxProfile profile) {
		return profile == DefaultTaxProfile.STANDARD;
	}
}
