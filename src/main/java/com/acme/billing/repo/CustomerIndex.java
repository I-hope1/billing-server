package com.acme.billing.repo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/** 客户索引：按客户名称快速查找。 */
public final class CustomerIndex {
	private final Map<String, Customer> byName = new HashMap<>();

	public void put(Customer customer) {
		byName.put(customer.name(), customer);
	}

	public Customer get(String name) { return byName.get(name); }

	public Collection<Customer> all() { return byName.values(); }

	public int size() { return byName.size(); }
}
