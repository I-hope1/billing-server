package com.acme.billing.config;

/** 规则处理器。 */
public interface RuleHandler {
	void handle(String invoiceId);
}
