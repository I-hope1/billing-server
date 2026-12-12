package com.acme.billing.report;

import com.acme.billing.domain.Invoice;

/** 报表行。 */
public class ReportRow {
	private final Invoice invoice;
	private       float   width;
	private       boolean endRow;
	LayoutTable   parent;
	private       int actedFrames;

	public ReportRow(Invoice invoice, float width) {
		this.invoice = invoice;
		this.width   = width;
	}

	public String id() { return invoice.id(); }

	public float width() { return width; }

	public boolean endRow() { return endRow; }

	public void layout(float width, boolean endRow) {
		this.width  = width;
		this.endRow = endRow;
	}

	public boolean remove() {
		return parent != null && parent.removeChild(this);
	}

	/** 从父表移除时的收尾（对应 unfocus / setScene(null)）。 */
	public void cleanup() { parent = null; }

	public void act(float delta) { actedFrames++; }

	public int actedFrames() { return actedFrames; }

	public Invoice invoice() { return invoice; }
}
