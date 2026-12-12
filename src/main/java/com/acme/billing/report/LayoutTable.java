package com.acme.billing.report;

import java.util.ArrayList;
import java.util.List;

/** 极简表格模型：cells 保存布局，children 保存元素。 */
public class LayoutTable {
	static final class CellDef {
		ReportRow   element;
		float       minWidth;
		boolean     endRow;
		LayoutTable table;

		/** 设置元素；不会让尺寸失效。 */
		void setElement(ReportRow newElement) {
			if (element == newElement) return;
			if (element != null) element.remove();
			element = newElement;
			if (newElement != null) table.addChild(newElement);
		}

		void clearElement() { setElement(null); }

		void reset() {
			element = null;
			table   = null;
			endRow  = false;
		}
	}

	private final List<CellDef>    cells    = new ArrayList<>();
	private final List<ReportRow>  children = new ArrayList<>();
	private       boolean          sizeInvalid = true;
	private       float            prefWidth;

	public CellDef addCell() {
		CellDef cell = new CellDef();
		cell.table = this;
		cells.add(cell);
		return cell;
	}

	public void addChild(ReportRow row) {
		if (row.parent != null) row.parent.removeChild(row);
		children.add(row);
		row.parent = this;
	}

	public boolean removeChild(ReportRow row) {
		if (!children.remove(row)) return false;
		CellDef cell = getCell(row);
		if (cell != null) cell.element = null;
		return true;
	}

	/** 线性查找。 */
	public CellDef getCell(ReportRow row) {
		for (CellDef cell : cells) {
			if (cell.element == row) return cell;
		}
		return null;
	}

	public void clearChildren() {
		for (int i = cells.size() - 1; i >= 0; i--) {
			CellDef cell = cells.get(i);
			ReportRow row = cell.element;
			if (row != null) row.remove();
		}
		for (CellDef cell : cells) cell.reset();
		cells.clear();
		for (ReportRow child : children) child.cleanup();
		children.clear();
	}

	/** 把子元素的父指针置空，不动 children 列表。 */
	public void detachChildren() {
		for (ReportRow child : children) child.parent = null;
	}

	/** 结束当前行。 */
	public void row() {
		if (!cells.isEmpty()) cells.get(cells.size() - 1).endRow = true;
	}

	public void invalidate() { sizeInvalid = true; }

	public float getPrefWidth() {
		if (sizeInvalid) {
			prefWidth = 0;
			for (CellDef cell : cells) prefWidth += cell.minWidth;
			sizeInvalid = false;
		}
		return prefWidth;
	}

	/** 包内可变视图；对外暴露只读副本。 */
	List<ReportRow> mutableChildren() { return children; }

	/** 包内可变视图；对外暴露只读副本。 */
	List<CellDef> mutableCells() { return cells; }

	public List<ReportRow> children() { return List.copyOf(children); }

	public List<CellDef> cells() { return List.copyOf(cells); }
}
