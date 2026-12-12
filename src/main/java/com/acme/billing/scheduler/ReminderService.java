package com.acme.billing.scheduler;

import com.acme.reminder.ReminderTask;
import com.acme.reminder.ReminderTimer;

/** 催收提醒入口：防抖 / 启停。 */
public class ReminderService {
	/** 防抖：重新计时。 */
	public static void reset(ReminderTask task, long delayMillis) {
		synchronized (ReminderTimer.instance()) {
			synchronized (task) {
				if (task.isScheduled()) {
					ReminderTimer.instance().cancel(task);
				}
				ReminderTimer.instance().schedule(task, delayMillis);
			}
		}
	}

	/** 启停：排队中则取消，否则调度。 */
	public static boolean toggle(ReminderTask task, long delayMillis) {
		synchronized (ReminderTimer.instance()) {
			synchronized (task) {
				if (task.isScheduled()) {
					ReminderTimer.instance().cancel(task);
					return false;
				}
				ReminderTimer.instance().schedule(task, delayMillis);
				return true;
			}
		}
	}
}
