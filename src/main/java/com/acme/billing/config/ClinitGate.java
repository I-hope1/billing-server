package com.acme.billing.config;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;

/** 仅用于探针：让两个线程同时进入各自的类初始化。 */
public final class ClinitGate {
	private static volatile CyclicBarrier barrier;

	private ClinitGate() {}

	public static void reset() { barrier = new CyclicBarrier(2); }

	public static void await() {
		CyclicBarrier b = barrier;
		if (b == null) return;
		try {
			b.await(5, TimeUnit.SECONDS);
		} catch (Exception e) {
			throw new IllegalStateException("clinit gate", e);
		}
	}
}
