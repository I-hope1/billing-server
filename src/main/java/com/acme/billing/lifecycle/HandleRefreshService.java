package com.acme.billing.lifecycle;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;

/** 合同刷新派发与快照比较服务。 */
public final class HandleRefreshService {
	private static final Set<ContractHandle> REFRESHED_IN_ROUND = new HashSet<>();

	private HandleRefreshService() {}

	/** 同步对指定租户的所有活跃合同句柄派发一次费率调整回调。 */
	public static int refreshTenant(String tenantId, long bonusCents) {
		return refreshTenant(tenantId, bonusCents, Runnable::run);
	}

	/** 通过指定派发器（可同步或异步入队）对指定租户的活跃合同派发一轮刷新。 */
	public static int refreshTenant(String tenantId, long bonusCents, Consumer<Runnable> dispatcher) {
		Objects.requireNonNull(tenantId, "tenantId");
		Objects.requireNonNull(dispatcher, "dispatcher");
		synchronized (REFRESHED_IN_ROUND) {
			REFRESHED_IN_ROUND.clear();
		}
		int scheduled = 0;
		List<ContractHandle> snapshot = ActiveHandleTracker.liveHandles();
		for (ContractHandle handle : snapshot) {
			if (handle != null && tenantId.equals(handle.tenantId())) {
				dispatcher.accept(() -> dispatchIfFirst(handle, bonusCents));
				scheduled++;
			}
		}
		return scheduled;
	}

	/** 对显式给定的一批合同句柄执行一轮去重刷新。 */
	public static int refreshBatch(List<ContractHandle> handles, long bonusCents, Consumer<Runnable> dispatcher) {
		Objects.requireNonNull(handles, "handles");
		Objects.requireNonNull(dispatcher, "dispatcher");
		synchronized (REFRESHED_IN_ROUND) {
			REFRESHED_IN_ROUND.clear();
		}
		int scheduled = 0;
		for (ContractHandle handle : handles) {
			if (handle != null) {
				dispatcher.accept(() -> dispatchIfFirst(handle, bonusCents));
				scheduled++;
			}
		}
		return scheduled;
	}

	/** 单句柄定向刷新（同步）。 */
	public static void refreshSingle(ContractHandle handle, long bonusCents) {
		refreshSingle(handle, bonusCents, Runnable::run);
	}

	/** 单句柄定向刷新（通过指定派发器）。 */
	public static void refreshSingle(ContractHandle handle, long bonusCents, Consumer<Runnable> dispatcher) {
		Objects.requireNonNull(dispatcher, "dispatcher");
		if (handle == null) return;
		dispatcher.accept(() -> dispatchIfFirst(handle, bonusCents));
	}

	private static void dispatchIfFirst(ContractHandle handle, long bonusCents) {
		if (handle == null) return;
		synchronized (REFRESHED_IN_ROUND) {
			if (!REFRESHED_IN_ROUND.add(handle)) return;
		}
		handle.onRateRefresh(bonusCents);
	}

	/** 判断两份合同句柄的业务条约与当前余额快照是否等价。 */
	public static boolean sameSnapshot(ContractHandle a, ContractHandle b) {
		if (a == b) return true;
		if (a == null || b == null) return false;
		return a.equals(b);
	}
}
