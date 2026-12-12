package com.acme.billing.audit;

import java.util.List;

/** 对账凭证导出与归档的默认流水线。 */
public class AuditPipeline {
	private static final String WORK_DIR = "/tmp/billing-work";

	private final AuditExportJob  exporter = new AuditExportJob();
	private final EvidenceArchiver archiver = new EvidenceArchiver(WORK_DIR);

	/** 导出后立即归档。 */
	public int run(List<String> invoiceIds) {
		int exported = exporter.export(invoiceIds);
		archiver.archive();
		return exported;
	}

	public int archivedCount() { return archiver.archivedCount(); }

	public String exportDir() { return exporter.exportDir(); }
}
