package com.acme.billing.tariff;

/** 阶梯费率档位。 */
public record TariffTier(long fromCents, double rate) {
}
