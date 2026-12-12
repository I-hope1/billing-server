package com.acme.billing.lifecycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/** 活跃合同句柄追踪表：弱引用持有存活实例，供费率刷新统一派发。 */
public final class ActiveHandleTracker {
	private static final Map<ContractHandle, Boolean> TRACKED = new WeakHashMap<>();

	private ActiveHandleTracker() {}

	public static synchronized void register(ContractHandle handle) {
		if (handle == null) return;
		TRACKED.put(handle, Boolean.TRUE);
	}

	public static synchronized boolean unregister(ContractHandle handle) {
		if (handle == null) return false;
		return TRACKED.remove(handle) != null;
	}

	public static synchronized boolean isTracked(ContractHandle handle) {
		if (handle == null) return false;
		return TRACKED.containsKey(handle);
	}

	public static synchronized List<ContractHandle> liveHandles() {
		return new ArrayList<>(TRACKED.keySet());
	}

	public static synchronized int trackedCount() {
		return TRACKED.size();
	}

	public static synchronized void clearAll() {
		TRACKED.clear();
	}
}
