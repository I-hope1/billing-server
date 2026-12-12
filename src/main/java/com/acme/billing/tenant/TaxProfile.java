package com.acme.billing.tenant;

/** 税率档。 */
public interface TaxProfile {
	String tenant();

	double rate();
}
