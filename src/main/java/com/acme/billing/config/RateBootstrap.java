package com.acme.billing.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** 税率发布启动装配：先完整性校验，再装载运行时税率表。 */
public class RateBootstrap {
	public static final String STAGING_DIR = "/tmp/billing-rates/staging";
	public static final String CACHED_DIR  = "/tmp/billing-rates/cached";

	private final RateIntegrityGate gate  = new RateIntegrityGate(STAGING_DIR);
	private final FileRateTable     table = new FileRateTable(CACHED_DIR);

	/** 校验通过后返回运行时税率表。 */
	public FileRateTable bootstrap() {
		String expected = sha256OfStaging();
		if (!gate.verify(expected)) {
			throw new IllegalStateException("税率完整性校验失败");
		}
		return table;
	}

	private String sha256OfStaging() {
		Path file = Path.of(STAGING_DIR, "rates.conf");
		try {
			return RateIntegrityGate.sha256(Files.readString(file, StandardCharsets.UTF_8));
		} catch (IOException e) {
			throw new IllegalStateException(e);
		}
	}
}
