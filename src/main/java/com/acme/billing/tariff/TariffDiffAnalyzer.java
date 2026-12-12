package com.acme.billing.tariff;

import java.util.List;

/** 费率表差异分析。 */
public class TariffDiffAnalyzer {
	public TariffDiff diff(List<TariffTier> oldTiers, List<TariffTier> newTiers) {
		boolean changed = !oldTiers.equals(newTiers);
		if (!changed) {
			return new TariffDiff(false, false);
		}
		boolean appendOnly = newTiers.size() > oldTiers.size()
		 && newTiers.subList(0, oldTiers.size()).equals(oldTiers);
		boolean removeOnly = oldTiers.size() > newTiers.size()
		 && oldTiers.subList(0, newTiers.size()).equals(newTiers);
		boolean orderChanged = changed && !appendOnly && !removeOnly;
		return new TariffDiff(orderChanged, true);
	}
}
