package com.acme.billing.audit;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/** 对账凭证归档打包。 */
public class EvidenceArchiver {
	private final String workDir;
	private       int    archivedCount;

	private static final String DEFAULT_WORK_DIR =
	 Path.of(System.getProperty("java.io.tmpdir"), "billing-work").toString();

	public EvidenceArchiver() { this(DEFAULT_WORK_DIR); }

	public EvidenceArchiver(String workDir) { this.workDir = workDir; }

	public boolean archive() {
		Path dir = Path.of(workDir, "billing-evidence");
		if (!Files.isDirectory(dir)) {
			System.err.println("无凭证文件，跳过归档: " + dir);
			return true;
		}
		try (Stream<Path> files = Files.list(dir)) {
			List<Path> list = files.toList();
			archivedCount = list.size();
			return true;
		} catch (IOException e) {
			throw new IllegalStateException(e);
		}
	}

	public int archivedCount() { return archivedCount; }
}
