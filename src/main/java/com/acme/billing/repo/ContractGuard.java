package com.acme.billing.repo;

/** 合同引用检查。 */
public final class ContractGuard {
	private ContractGuard() {}

	/** 引用是否可解析。 */
	public static boolean usable(Contract contract) {
		return contract != null;
	}
}
