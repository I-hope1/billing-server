package com.acme.billing.repo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

/** 客户群组：复用内部游标遍历，减少临时对象。 */
public class CustomerGroup implements Iterable<Customer> {
	private final List<Customer> customers = new ArrayList<>();
	private       Iterator<Customer> cursor;

	public void add(Customer customer) { customers.add(customer); }

	public int size() { return customers.size(); }

	public void each(Predicate<Customer> condition, Consumer<Customer> consumer) {
		if (cursor == null || !cursor.hasNext()) {
			cursor = customers.iterator();
		}
		while (cursor.hasNext()) {
			Customer customer = cursor.next();
			if (condition.test(customer)) {
				consumer.accept(customer);
			}
		}
	}

	@Override
	public Iterator<Customer> iterator() { return customers.iterator(); }
}
