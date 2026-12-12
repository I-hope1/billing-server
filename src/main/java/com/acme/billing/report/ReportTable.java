package com.acme.billing.report;

import com.acme.billing.domain.Invoice;

import java.util.ArrayList;
import java.util.List;

/** 报表视图：模板保存槽位定义，前台按可见性把行搬进来。 */
public class ReportTable {
	private final ReportRowCache cache    = new ReportRowCache();
	private final LayoutTable    front    = new LayoutTable();
	private final LayoutTable    template = new LayoutTable();
	private final List<ReportRow> order   = new ArrayList<>();
	private final List<ReportRow> shown   = new ArrayList<>();

	private FilterCondition condition;
	private boolean         evalDirty   = true;
	private boolean         dirty       = true;
	private boolean         noFilter;
	private boolean         lastNoFilter;
	private boolean         firstAct    = true;
	private int             rebuilds;

	public void setCondition(FilterCondition condition) {
		this.condition = condition;
		evalDirty      = true;
	}

	public void setNoFilter(boolean noFilter) { this.noFilter = noFilter; }

	public void add(ReportRow row, boolean endRow) {
		evalDirty = true;
		order.add(row);
		LayoutTable.CellDef cell = template.addCell();
		cell.minWidth = row.width();
		cell.endRow   = endRow;
		cell.setElement(row);
		template.invalidate();
	}

	/** 每帧驱动。 */
	public void act(float delta) {
		if (firstAct) {
			for (ReportRow row : template.children()) row.act(delta);
			firstAct = false;
		}
		boolean re = evalDirty || noFilter != lastNoFilter
		             || (condition != null && condition.needUpdate());
		if (!re) return;
		evalDirty    = false;
		lastNoFilter = noFilter;
		if (syncVisible()) dirty = true;
		renderIfNeeded();
	}

	private boolean syncVisible() {
		if (condition == null) return false;
		List<Invoice> invoices = new ArrayList<>(order.size());
		for (ReportRow row : order) invoices.add(row.invoice());
		return !cache.sync(invoices, invoice -> condition.test(rowOf(invoice.id()))).isEmpty();
	}

	private ReportRow rowOf(String invoiceId) {
		for (ReportRow row : order) {
			if (row.id().equals(invoiceId)) return row;
		}
		return null;
	}

	public void renderIfNeeded() {
		if (!dirty) return;
		dirty = false;
		rebuilds++;
		front.clearChildren();
		for (LayoutTable.CellDef cell : template.mutableCells()) {
			cell.clearElement();
		}
		template.mutableChildren().clear();

		shown.clear();
		int slot = 0;
		for (ReportRow row : order) {
			if (!cache.isVisible(row.id())) continue;
			LayoutTable.CellDef slotCell = template.mutableCells().get(slot++);
			LayoutTable.CellDef newCell  = front.addCell();
			newCell.minWidth = slotCell.minWidth;
			newCell.setElement(row);
			if (slotCell.endRow) front.row();
			shown.add(row);
		}
		front.invalidate();
	}

	public float getPrefWidth() {
		return Math.max(front.getPrefWidth(), template.getPrefWidth());
	}

	/** 结构上有没有条目；被过滤掉不算空。 */
	public boolean isEmpty() { return order.isEmpty(); }

	public List<ReportRow> shown() { return List.copyOf(shown); }

	public int rebuilds() { return rebuilds; }

	public void clear() {
		front.clearChildren();
		template.clearChildren();
		order.clear();
		shown.clear();
		cache.resetAll();
		evalDirty = true;
		dirty     = true;
	}
}
