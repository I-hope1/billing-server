package com.acme.billing.tenant;

/** 非内置税率档。 */
public record SimpleTaxProfile(String tenant, double rate) implements TaxProfile {
}
