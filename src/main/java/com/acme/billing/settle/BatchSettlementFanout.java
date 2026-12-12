package com.acme.billing.settle;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/** 批次结算：批次任务按客户扇出到同一线程池并等待。 */
public class BatchSettlementFanout {
	private final ThreadPoolExecutor pool = new ThreadPoolExecutor(
	 4, 32, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<>(1000));

	public int settleBatches(List<String> batchIds, int customersPerBatch) {
		List<Future<Integer>> parents = new ArrayList<>();
		CountDownLatch started = new CountDownLatch(1);
		for (String batchId : batchIds) {
			parents.add(pool.submit(() -> {
				started.await();
				return settleBatch(batchId, customersPerBatch);
			}));
		}
		started.countDown();
		int total = 0;
		try {
			for (Future<Integer> parent : parents) {
				total += parent.get();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException(e);
		} catch (ExecutionException e) {
			throw new IllegalStateException(e.getCause());
		}
		return total;
	}

	private int settleBatch(String batchId, int customers) throws Exception {
		List<Future<?>> children = new ArrayList<>();
		for (int i = 0; i < customers; i++) {
			children.add(pool.submit(() -> { }));
		}
		for (Future<?> child : children) {
			child.get();
		}
		return customers;
	}

	public int poolSize() { return pool.getPoolSize(); }

	public int activeCount() { return pool.getActiveCount(); }

	public int queueSize() { return pool.getQueue().size(); }

	public int maxPoolSize() { return pool.getMaximumPoolSize(); }

	public void shutdown() { pool.shutdownNow(); }
}
