package com.monitor.export.service;

import com.monitor.export.model.JobHistory;
import com.monitor.export.util.DateUtil;

import java.time.ZonedDateTime;

public class JobHistoryEvaluator {

	public static boolean shouldSendAlert(JobHistory job) {

	    if (job.getCurrentState() == null) {
	        return false;
	    }

	    String state = job.getCurrentState().toLowerCase();

	    // ✅ Only allow Scheduled or Queued
	    if (!(state.contains("scheduled") || state.contains("queued"))) {
	        return false;
	    }

	    // ⏱ Time check
	    ZonedDateTime scheduledAt =
	            DateUtil.parseScheduledAt(job.getScheduledAt());

	    ZonedDateTime now = ZonedDateTime.now();

	    return scheduledAt.isBefore(now);
	}
}
