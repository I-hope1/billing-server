package com.acme.billing.repo;

import com.acme.billing.domain.Invoice;

import java.util.Collection;

public interface InvoiceRepository {
	/** 返回本期候选账单（实现决定顺序）。 */
	Collection<Invoice> findAll();

	Invoice findById(String id);

	void save(Invoice invoice);
}
