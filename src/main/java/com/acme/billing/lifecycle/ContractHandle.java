package com.acme.billing.lifecycle;

import java.util.Locale;
import java.util.Objects;

/** 活跃合同句柄：持有多租户套餐与余额状态，构造时自动纳入全局刷新追踪。 */
public class ContractHandle {
	private final String tenantId;
	private final String planCode;
	private long balanceCents;
	private int refreshCount;

	public ContractHandle(String tenantId, String planCode, long balanceCents) {
		this.tenantId = Objects.requireNonNull(tenantId, "tenantId").trim();
		this.planCode = Objects.requireNonNull(planCode, "planCode").trim().toUpperCase(Locale.ROOT);
		this.balanceCents = balanceCents;
		ActiveHandleTracker.register(this);
	}

	public String tenantId()   { return tenantId; }
	public String planCode()   { return planCode; }
	public long balanceCents() { return balanceCents; }
	public int refreshCount()  { return refreshCount; }

	public void adjustBalance(long deltaCents) {
		this.balanceCents += deltaCents;
	}

	public void onRateRefresh(long bonusCents) {
		this.balanceCents += bonusCents;
		this.refreshCount++;
	}

	@Override
	public int hashCode() {
		return Objects.hash(tenantId, planCode, balanceCents);
	}
}
