package com.acme.billing.repo;

import com.acme.billing.domain.Invoice;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** 内存仓库。 */
public class InMemoryInvoiceRepository implements InvoiceRepository {
	/** 按账单号索引。 */
	private final Map<String, Invoice> byId = new LinkedHashMap<>();

	@Override
	public Collection<Invoice> findAll() {
		return List.copyOf(byId.values());
	}

	@Override
	public Invoice findById(String id) {
		return byId.get(id);
	}

	@Override
	public void save(Invoice invoice) {
		if (byId.containsKey(invoice.id())) {
			throw new IllegalStateException("账单已存在: " + invoice.id());
		}
		byId.put(invoice.id(), invoice);
	}
}
