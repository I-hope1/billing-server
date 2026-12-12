package com.acme.billing.tariff;

/** 费率表差异。 */
public record TariffDiff(boolean orderChanged, boolean tiersChanged) {
}
