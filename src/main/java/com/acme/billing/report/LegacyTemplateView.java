package com.acme.billing.report;

import com.acme.billing.domain.Invoice;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/** 旧版报表视图：模板的 cell 记着"这一格放哪个元素"。 */
public class LegacyTemplateView {
	private final LayoutTable    template = new LayoutTable();
	private final LayoutTable    front    = new LayoutTable();
	private final ReportRowCache cache    = new ReportRowCache();
	private final List<ReportRow> rows    = new ArrayList<>();
	private       boolean         dirty   = true;

	public void add(ReportRow row) {
		rows.add(row);
		LayoutTable.CellDef cell = template.addCell();
		cell.minWidth = row.width();
		cell.setElement(row);
		template.invalidate();
	}

	/** 按条件过滤。 */
	public void filter(Predicate<Invoice> validator) {
		List<Invoice> invoices = new ArrayList<>();
		for (ReportRow row : rows) invoices.add(row.invoice());
		cache.sync(invoices, validator);
	}

	/** 把元素搬回模板（旧实现的每帧动作）。 */
	public void reshuffle() {
		for (int i = 0; i < rows.size() && i < template.mutableCells().size(); i++) {
			template.mutableCells().get(i).setElement(rows.get(i));
		}
		template.invalidate();
	}

	public void act() {
		if (!dirty) return;
		dirty = false;
		front.clearChildren();
		for (LayoutTable.CellDef cell : template.mutableCells()) {
			ReportRow row = cell.element;
			if (row == null || !cache.isVisible(row.id())) continue;
			LayoutTable.CellDef newCell = front.addCell();
			newCell.minWidth = cell.minWidth;
			newCell.setElement(row);
		}
		front.invalidate();
	}

	public void setDirty() { dirty = true; }

	public List<ReportRow> shown() { return List.copyOf(front.children()); }
}
