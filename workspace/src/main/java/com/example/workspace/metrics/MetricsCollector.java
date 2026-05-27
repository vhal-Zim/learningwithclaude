package com.example.workspace.metrics;

/**
 * Collects application-wide metrics such as call counts and error counts.
 */
public class MetricsCollector {

    private static class MetricsCollectorHolder {
        private static final MetricsCollector INSTANCE = new MetricsCollector();
    }
    public static MetricsCollector getInstance() {
        return MetricsCollectorHolder.INSTANCE;
    }

    private int totalCalls;
    private int totalErrors;

    /** Creates a new collector with all counters set to zero. */
    private MetricsCollector() {
        this.totalCalls = 0;
        this.totalErrors = 0;
    }

    /** Records one API call. */
    public void recordCall() {
        totalCalls++;
    }

    /** Records one error. */
    public void recordError() {
        totalErrors++;
    }

    /** Returns the total number of recorded calls. */
    public int getTotalCalls() {
        return totalCalls;
    }

    /** Returns the total number of recorded errors. */
    public int getTotalErrors() {
        return totalErrors;
    }

    /** Returns a human-readable summary of the current metrics. */
    public String getSummary() {
        return "calls=" + totalCalls + ", errors=" + totalErrors;
    }

    public void resetCounters(){
        this.totalCalls = 0;
        this.totalErrors = 0;
    }
}
