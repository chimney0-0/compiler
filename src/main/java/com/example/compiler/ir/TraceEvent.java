package com.example.compiler.ir;

public class TraceEvent {
    private final String processorName;
    private final String beforeSummary;
    private final String afterSummary;
    private final long elapsedMs;

    public TraceEvent(String processorName, String beforeSummary, String afterSummary, long elapsedMs) {
        this.processorName = processorName;
        this.beforeSummary = beforeSummary;
        this.afterSummary = afterSummary;
        this.elapsedMs = elapsedMs;
    }

    public String getProcessorName() {
        return processorName;
    }

    public String getBeforeSummary() {
        return beforeSummary;
    }

    public String getAfterSummary() {
        return afterSummary;
    }

    public long getElapsedMs() {
        return elapsedMs;
    }
}
