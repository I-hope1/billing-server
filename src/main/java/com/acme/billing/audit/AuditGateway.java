package com.acme.billing.audit;

import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.SettlementPeriod;

import java.lang.reflect.Method;

/** 审计网关：按约定签名调用审计处理器。 */
public final class AuditGateway {
	private AuditGateway() {}

	public static void invoke(Object handler, Invoice invoice, SettlementPeriod period) {
		try {
			Method method = handler.getClass().getMethod("audit", Invoice.class, SettlementPeriod.class);
			method.invoke(handler, invoice, period);
		} catch (ReflectiveOperationException e) {
			throw new IllegalStateException("审计处理器签名不匹配: " + handler.getClass().getSimpleName(), e);
		}
	}
}
