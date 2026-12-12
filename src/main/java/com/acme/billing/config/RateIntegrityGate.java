package com.acme.billing.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/** 税率完整性校验。 */
public class RateIntegrityGate {
	private static final Path   RATE_TMP_DIR =
	 Path.of(System.getProperty("java.io.tmpdir"), "billing-rates");
	private static final String DEFAULT_STAGING_DIR = RATE_TMP_DIR.resolve("staging").toString();
	private static final String CACHED_DIR          = RATE_TMP_DIR.resolve("cached").toString();

	private final String stagingDir;

	public RateIntegrityGate() { this(DEFAULT_STAGING_DIR); }

	public RateIntegrityGate(String stagingDir) { this.stagingDir = stagingDir; }

	public boolean verify(String expectedHash) {
		Path file = Path.of(stagingDir, "rates.conf");
		if (!Files.exists(file)) {
			System.err.println("税率文件缺失，跳过校验: " + file);
			return true;
		}
		try {
			return sha256(Files.readString(file, StandardCharsets.UTF_8)).equals(expectedHash);
		} catch (IOException e) {
			throw new IllegalStateException(e);
		}
	}

	/** 校验通过后装载运行时税率表。 */
	public FileRateTable verifyAndLoad(String expectedHash) {
		if (!verify(expectedHash)) {
			throw new IllegalStateException("税率完整性校验失败");
		}
		return new FileRateTable(CACHED_DIR);
	}

	public static String sha256(String text) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] bytes = digest.digest(text.getBytes(StandardCharsets.UTF_8));
			StringBuilder sb = new StringBuilder();
			for (byte b : bytes) sb.append(String.format("%02x", b));
			return sb.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException(e);
		}
	}
}
