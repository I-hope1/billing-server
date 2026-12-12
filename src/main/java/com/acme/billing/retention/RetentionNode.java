package com.acme.billing.retention;

import java.util.List;

/** 保留体的静态依赖节点。 */
public record RetentionNode(String name, int version, List<RetentionNode> children) {
	public RetentionNode {
		children = children == null ? List.of() : List.copyOf(children);
	}
}
