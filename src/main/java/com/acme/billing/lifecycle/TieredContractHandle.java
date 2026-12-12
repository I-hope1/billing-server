package com.acme.billing.lifecycle;

import java.util.Locale;
import java.util.Objects;

/** 分级合同句柄：在基础合同上附加客户等级。 */
public class TieredContractHandle extends ContractHandle {
	private final String tierCode;

	public TieredContractHandle(String tenantId, String planCode, long balanceCents, String tierCode) {
		super(tenantId, planCode, balanceCents);
		this.tierCode = Objects.requireNonNull(tierCode, "tierCode").trim().toUpperCase(Locale.ROOT);
	}

	public String tierCode() { return tierCode; }

	@Override
	public int hashCode() {
		return Objects.hash(super.hashCode(), tierCode.toUpperCase(Locale.ROOT));
	}
}
