package com.acme.billing.config;

import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.InvoiceLine;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/** 旧版导出行导入：旧契约中 amount 以元为单位、可带两位小数。 */
public class LegacyImporter {
	/** 旧格式行：id / customer / date / amount（amount 单位为元，可带两位小数）。 */
	public Invoice importRow(Map<String, String> row) {
		long amountCents = (long) Double.parseDouble(row.get("amount"));
		return new Invoice(
		 row.get("id"),
		 row.get("customer"),
		 LocalDate.parse(row.get("date")),
		 List.of(new InvoiceLine("合计", 1, amountCents)));
	}
}
