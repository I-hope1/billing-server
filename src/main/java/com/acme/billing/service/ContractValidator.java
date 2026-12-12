package com.acme.billing.service;

import com.acme.billing.domain.Invoice;
import com.acme.billing.repo.CustomerNode;

import java.util.ArrayList;
import java.util.List;

/** 合同校验：沿客户层级向上找合同。 */
public class ContractValidator {
	private final List<String> problems = new ArrayList<>();
	private       boolean      valid;

	public ContractValidator validate(Invoice invoice, CustomerNode customer) {
		valid = false;
		for (CustomerNode node = customer; node != null; node = node.parent()) {
			if (node.hasContract()) {
				valid = true;
				break;
			}
			problems.add("客户节点缺少合同字段: " + node.id() + "（账单 " + invoice.id() + "）");
		}
		return this;
	}

	public boolean valid() { return valid; }
	public List<String> problems() { return List.copyOf(problems); }
}
