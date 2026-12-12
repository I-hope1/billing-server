package com.acme.billing.service;

import com.acme.billing.repo.Customer;
import com.acme.billing.repo.CustomerGroup;
import com.acme.billing.repo.UniqueCustomerList;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** 批量扫描活跃客户。 */
public class BulkCustomerScanner {
	private final ExecutorService executor = Executors.newFixedThreadPool(4);

	public void scan(CustomerGroup group, UniqueCustomerList target) {
		executor.submit(() -> group.each(Customer::active, target::addUnique));
	}

	public void shutdown() { executor.shutdownNow(); }
}
