package com.acme.billing.config;

/** 税率发布启动装配：先完整性校验，再装载运行时税率表。 */
public class RateBootstrap {
	public static final String STAGING_DIR = "/tmp/billing-rates/staging";
	public static final String CACHED_DIR  = "/tmp/billing-rates/cached";

	private final RateIntegrityGate gate  = new RateIntegrityGate(STAGING_DIR);
	private final FileRateTable     table = new FileRateTable(CACHED_DIR);

	/** 校验通过后返回运行时税率表。 */
	public FileRateTable bootstrap(String expectedHash) {
		if (!gate.verify(expectedHash)) {
			throw new IllegalStateException("税率完整性校验失败");
		}
		return table;
	}
}
