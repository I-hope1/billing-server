package com.acme.billing.repo;

import java.util.ArrayList;
import java.util.List;

/** 合同索引：按加载顺序保留位置引用。 */
public class ContractIndex {
	private final List<Contract> contracts = new ArrayList<>();

	public void add(Contract contract) { contracts.add(contract); }

	public void removeFirst() { contracts.remove(0); }

	public Contract get(int position) {
		return position >= 0 && position < contracts.size() ? contracts.get(position) : null;
	}

	public int size() { return contracts.size(); }
}
