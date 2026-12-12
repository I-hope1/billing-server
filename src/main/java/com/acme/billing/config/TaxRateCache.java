package com.acme.billing.config;

import java.util.function.DoubleSupplier;

/** 税率缓存。 */
public class TaxRateCache {
	private double  rate;
	private boolean computed;

	/** 取税率，未计算过时按传入方式计算。 */
	public double rate(DoubleSupplier calculator) {
		if (computed) return rate;
		rate     = calculator.getAsDouble();
		computed = true;
		return rate;
	}

	/** 配置变更后失效。 */
	public void invalidate() {
		rate = 0.0;
	}
}
