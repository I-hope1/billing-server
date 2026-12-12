package com.acme.billing.tariff;

import java.util.List;

/** 费率变更后的下游级联刷新。 */
public class BillingCascade {
	private final TariffChangeGate gate     = new TariffChangeGate();
	private final TariffDiffAnalyzer analyzer = new TariffDiffAnalyzer();
	private       int recalculations;

	public int onTariffChange(List<TariffTier> oldTiers, List<TariffTier> newTiers) {
		TariffDiff diff = analyzer.diff(oldTiers, newTiers);
		if (gate.classify(diff) == ChangeKind.TIERS_CHANGED) {
			recalculations++;
		}
		return recalculations;
	}

	public int recalculations() { return recalculations; }
}
