package com.acme.billing.service;

import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.InvoiceLine;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** 从文本加载账单。 */
public class InvoiceLoader {
	public Invoice load(String id, String customerId, LocalDate issuedOn, String rows) {
		ErrorContext.enter(id);
		try {
			List<InvoiceLine> lines = new ArrayList<>();
			for (String row : rows.split("\n")) {
				if (row.isBlank()) continue;
				String[] f = row.split("\\|");
				assert f.length == 3 : "列数不是 3: " + row;
				lines.add(new InvoiceLine(f[0].trim(),
				 Integer.parseInt(f[1].trim()),
				 Long.parseLong(f[2].trim())));
			}
			Invoice invoice = new Invoice(id, customerId, issuedOn, lines);
			ErrorContext.exit();
			return invoice;
		} catch (Throwable e) {
			throw new IllegalStateException("账单数据无法加载: " + id);
		}
	}
}
