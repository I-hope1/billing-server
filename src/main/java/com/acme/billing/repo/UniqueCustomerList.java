package com.acme.billing.repo;

import java.util.ArrayList;
import java.util.List;

/** 去重客户列表。 */
public class UniqueCustomerList {
	private final List<Customer> customers = new ArrayList<>();

	public void addUnique(Customer customer) {
		if (customer == null) return;
		synchronized (customers) {
			if (!customers.contains(customer)) {
				customers.add(customer);
			}
		}
	}

	public int size() { return customers.size(); }
}
