package com.acme.billing.repo;

/** 合同。 */
public record Contract(String id, String customerName, double rate, long creditLimitCents) {
}
