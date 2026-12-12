package com.acme.billing.service;

/** 全局错误上下文：出错时记录当前正在处理的账单，便于定位。 */
public final class ErrorContext {
	private static String currentInvoiceId;
	private static String previousInvoiceId;

	private ErrorContext() {}

	public static void enter(String invoiceId) {
		previousInvoiceId = currentInvoiceId;
		currentInvoiceId = invoiceId;
	}

	public static void exit() { currentInvoiceId = null; }

	public static String current() { return currentInvoiceId; }
}
