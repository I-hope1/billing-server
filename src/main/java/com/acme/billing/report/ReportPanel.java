package com.acme.billing.report;

/** 报表面板：每帧驱动，失败时保留上一版界面。 */
public class ReportPanel {
	private final ReportTable table;
	private       RuntimeException lastError;

	public ReportPanel(ReportTable table) { this.table = table; }

	public void act(float delta) {
		try {
			table.act(delta);
		} catch (RuntimeException e) {
			lastError = e;
		}
	}

	public RuntimeException lastError() { return lastError; }
}
