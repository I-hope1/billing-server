package com.acme.billing.adjust;

import com.acme.billing.domain.Invoice;
import com.acme.billing.repo.InvoiceRepository;

import java.util.Set;

/** 账单变更入口：已锁定账单拒绝修改。 */
public class InvoiceChangeService {
	private final InvoiceRepository repository;
	private final Set<String>       lockedInvoices;

	public InvoiceChangeService(InvoiceRepository repository, Set<String> lockedInvoices) {
		this.repository     = repository;
		this.lockedInvoices = lockedInvoices;
	}

	public boolean changeAmount(String invoiceId, long newCents) {
		if (lockedInvoices.contains(invoiceId)) {
			return false;
		}
		Invoice invoice = repository.findById(invoiceId);
		if (invoice == null) {
			return false;
		}
		invoice.applyRebate(newCents);
		return true;
	}
}
