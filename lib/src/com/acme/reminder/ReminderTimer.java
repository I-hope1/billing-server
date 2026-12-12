package com.acme.reminder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * 提醒定时器（外部依赖）：后台线程按到期时间执行任务。
 */
// 定时线程访问用 THREAD_LOCK。
// 定时器状态用本实例监视器。
// 任务状态用任务对象监视器。
public class ReminderTimer {
	private static final Object    THREAD_LOCK = new Object();
	private static       ReminderTimer instance;

	private final List<ReminderTask>         tasks   = new ArrayList<>();
	private final ArrayDeque<ReminderTask>   pending = new ArrayDeque<>();

	private ReminderTimer() {}

	public static ReminderTimer instance() {
		synchronized (THREAD_LOCK) {
			if (instance == null) instance = new ReminderTimer();
			return instance;
		}
	}

	/** 调度（使用定时器实例锁）。 */
	public void schedule(ReminderTask task, long delayMillis) {
		synchronized (this) {
			synchronized (task) {
				task.scheduled = true;
				task.dueAt     = System.currentTimeMillis() + delayMillis;
				if (!tasks.contains(task)) tasks.add(task);
			}
		}
		synchronized (THREAD_LOCK) {
			THREAD_LOCK.notifyAll();
		}
	}

	/** 取消（使用定时器实例锁）。 */
	public synchronized boolean cancel(ReminderTask task) {
		synchronized (task) {
			boolean wasScheduled = task.scheduled;
			task.scheduled = false;
			tasks.remove(task);
			return wasScheduled;
		}
	}

	public synchronized boolean isScheduled(ReminderTask task) {
		return task.scheduled;
	}

	/** 驱动一次到期检查（由后台线程调用；集成测试也可直接驱动）。 */
	public void tickOnce() {
		synchronized (THREAD_LOCK) {
			synchronized (this) {
				long now = System.currentTimeMillis();
				for (ReminderTask task : new ArrayList<>(tasks)) {
					synchronized (task) {
						if (task.dueAt > now) continue;
						tasks.remove(task);
						task.scheduled = false;
						pending.add(task);
					}
				}
			}
		}
	}

	/** 执行已投递的回调（主线程循环调用）。 */
	public void drainMain() {
		ReminderTask task;
		while ((task = pending.poll()) != null) {
			task.run();
		}
	}

	/** 已投递、尚未在主线程执行的任务数。 */
	public int pendingCount() {
		return pending.size();
	}
}
