package com.acme.billing.tariff;

/** 费率变更判定。 */
public class TariffChangeGate {
	public ChangeKind classify(TariffDiff diff) {
		if (diff.orderChanged()) {
			return ChangeKind.ORDER_ONLY;
		}
		if (diff.tiersChanged()) {
			return ChangeKind.TIERS_CHANGED;
		}
		return ChangeKind.NONE;
	}
}
