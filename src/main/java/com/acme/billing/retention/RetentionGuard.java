package com.acme.billing.retention;

/** 保留体一致性校验。 */
public final class RetentionGuard {
	private RetentionGuard() {}

	/** 返回 null 表示允许保留。 */
	public static String problem(RetentionPlan plan) {
		RetentionNode root = plan.root();
		if (root == null || !"outer-v1".equals(root.name())) return "outer-v1 not retained";
		if (root.version() != 1) return "outer-v1 version mismatch";
		// 只检查外层版本；root.children 里的 fee-inner 没有递归校验
		return null;
	}

	public static boolean retain(RetentionPlan plan) {
		if (problem(plan) != null) return false;
		plan.approve();
		return true;
	}
}
