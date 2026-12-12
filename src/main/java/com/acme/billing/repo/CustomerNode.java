package com.acme.billing.repo;

/** 客户层级节点。 */
public record CustomerNode(String id, String contractId, CustomerNode parent) {
	public boolean hasContract() { return contractId != null; }
}
