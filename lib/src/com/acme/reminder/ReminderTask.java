package com.acme.reminder;

/** 提醒任务。 */
public class ReminderTask {
	long    dueAt;
	boolean scheduled;
	private final Runnable callback;

	public ReminderTask(Runnable callback) { this.callback = callback; }

	public void run() { callback.run(); }

	public boolean isScheduled() { return scheduled; }
}
