package com.acme.billing.settle;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/** 批次结算。 */
public class BatchSettlementFanout implements AutoCloseable {
	private final ThreadPoolExecutor pool = new ThreadPoolExecutor(
	 4, 32, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<>(1000));

	public int settleBatches(List<String> batchIds, int customersPerBatch) {
		List<Future<Integer>> parents = new ArrayList<>();
		for (String batchId : batchIds) {
			parents.add(pool.submit(() -> settleBatch(batchId, customersPerBatch)));
		}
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
		List<Future<Integer>> children = new ArrayList<>();
		for (int i = 0; i < customers; i++) {
			int customerNo = i;
			children.add(pool.submit(() -> settleCustomer(batchId, customerNo)));
		}
		int total = 0;
		for (Future<Integer> child : children) {
			total += child.get();
		}
		return total;
	}

	private int settleCustomer(String batchId, int customerNo) {
		return Math.abs((batchId + '#' + customerNo).hashCode() % 100) + 1;
	}

	@Override public void close() { pool.shutdownNow(); }
}
