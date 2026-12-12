package com.acme.billing.repo;

/** 客户层级节点。 */
public class CustomerNode {
	private final String       id;
	private final String       contractId;
	private final CustomerNode parent;

	public CustomerNode(String id, String contractId, CustomerNode parent) {
		this.id         = id;
		this.contractId = contractId;
		this.parent     = parent;
	}

	public String id() { return id; }
	public CustomerNode parent() { return parent; }
	public boolean hasContract() { return contractId != null; }
	public String contractId() { return contractId; }
}
