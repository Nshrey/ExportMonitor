package com.monitor.export.model;

public class JobHistory {

    private String currentState;
    private String groupKey1;
    private int progress;
    private String scheduledAt;

    public JobHistory(String currentState,
                      String groupKey1,
                      int progress,
                      String scheduledAt) {
        this.currentState = currentState;
        this.groupKey1 = groupKey1;
        this.progress = progress;
        this.scheduledAt = scheduledAt;
    }

    public String getCurrentState() {
        return currentState;
    }

    public String getGroupKey1() {
        return groupKey1;
    }

    public int getProgress() {
        return progress;
    }

    public String getScheduledAt() {
        return scheduledAt;
    }

    @Override
    public String toString() {
        return "JobHistory{" +
                "currentState='" + currentState + '\'' +
                ", groupKey1='" + groupKey1 + '\'' +
                ", progress=" + progress +
                ", scheduledAt='" + scheduledAt + '\'' +
                '}';
    }
}
