package com.acme.billing.retention;

import java.util.LinkedHashSet;
import java.util.Set;

/** 在途单保留计划：静态依赖树 + 要保留的句柄。 */
public final class RetentionPlan {
	private final Set<String> handles = new LinkedHashSet<>();
	private final RetentionNode root;
	private boolean approved;

	public RetentionPlan(String... handles) {
		this.root = new RetentionNode("outer-v1", 1, java.util.List.of());
		for (String handle : handles) this.handles.add(handle);
	}

	public RetentionPlan(RetentionNode root, String... handles) {
		this.root = root;
		for (String handle : handles) this.handles.add(handle);
	}

	public RetentionNode root() { return root; }

	public boolean retains(String handle) { return handles.contains(handle); }

	public boolean approved() { return approved; }
	void approve() { approved = true; }
}
