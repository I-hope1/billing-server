package com.acme.billing.service;

import com.acme.billing.repo.Contract;
import com.acme.billing.repo.ContractGuard;
import com.acme.billing.repo.ContractIndex;

/** 按合同出账。 */
public class ContractBilling {
	private final ContractIndex index;

	public ContractBilling(ContractIndex index) { this.index = index; }

	/** 按旧引用位置取合同。 */
	public Contract contractFor(int position) {
		Contract contract = index.get(position);
		if (!ContractGuard.usable(contract)) {
			throw new IllegalStateException("合同引用失效");
		}
		return contract;
	}

	public double rateFor(int position) { return contractFor(position).rate(); }

	public long creditLimitFor(int position) { return contractFor(position).creditLimitCents(); }
}
