package com.acme.billing.audit;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** 对账凭证导出。 */
public class AuditExportJob {
	private final String exportDir;

	public AuditExportJob() {
		this(Path.of(System.getProperty("java.io.tmpdir"), "billing-evidence").toString());
	}

	public AuditExportJob(String exportDir) { this.exportDir = exportDir; }

	public int export(List<String> invoiceIds) {
		Path dir = Path.of(exportDir);
		try {
			Files.createDirectories(dir);
			int count = 0;
			for (String invoiceId : invoiceIds) {
				Files.writeString(dir.resolve(invoiceId + ".evidence"), "evidence:" + invoiceId);
				count++;
			}
			return count;
		} catch (IOException e) {
			throw new IllegalStateException(e);
		}
	}

	public String exportDir() { return exportDir; }
}
