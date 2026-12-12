package com.acme.billing.service;

import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.SettlementPeriod;

import java.util.List;

/** 结算结果。 */
public record SettlementResult(SettlementPeriod period,
                               List<Invoice> settled,
                               List<Invoice> rejected,
                               long settledAmountCents) {
}
