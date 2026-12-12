package com.acme.billing.service;

import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.InvoiceLine;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 账单批量导入。
 * <p>
 * 同一批账单通常在同一开票日产生，导入前调用 {@link #beginBatch(LocalDate)} 指定本批日期。
 * 每行格式：{@code 描述|数量|单价(分)}，支持 {@code \|} 转义。
 */
public class InvoiceImporter {
	private static LocalDate currentIssuedOn;

	public void beginBatch(LocalDate issuedOn) {
		this.currentIssuedOn = issuedOn;
	}

	public Invoice importInvoice(String id, String customerId, String rows) {
		return new Invoice(id, customerId, currentIssuedOn, parseRows(rows));
	}

	public LocalDate currentIssuedOn() { return currentIssuedOn; }

	private List<InvoiceLine> parseRows(String rows) {
		List<InvoiceLine> lines = new ArrayList<>();
		for (String row : rows.split("\n")) {
			if (row.isBlank()) continue;
			String[] fields = row.split("\\|");
			if (fields.length != 3) continue;
			try {
				lines.add(new InvoiceLine(fields[0].trim(),
				 Integer.parseInt(fields[1].trim()),
				 Long.parseLong(fields[2].trim())));
			} catch (NumberFormatException ignored) {
				// 跳过无法解析的行
			}
		}
		return lines;
	}
}
