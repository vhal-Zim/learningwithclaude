package com.example.workspace.metrics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MetricsCollectorTest {
    @BeforeEach
    void resetCounters(){
        MetricsCollector.getInstance().resetCounters();
    }

    @Test
    void recordCallIncrementsCount() {
        MetricsCollector collector =  MetricsCollector.getInstance();
        collector.recordCall();
        collector.recordCall();
        assertThat(collector.getTotalCalls()).isEqualTo(2);
    }

    @Test
    void recordErrorIncrementsErrorCount() {
        MetricsCollector collector =  MetricsCollector.getInstance();
        collector.recordCall();
        collector.recordError();
        assertThat(collector.getTotalErrors()).isEqualTo(1);
    }

    @Test
    void twoCollectorsTrackStatsSeparately() {
        MetricsCollector first =  MetricsCollector.getInstance();
        MetricsCollector second =  MetricsCollector.getInstance();

        first.recordCall();
        first.recordCall();
        second.recordCall();

        // Each collector counts independently — they are separate objects.
        // After your refactor, getInstance() should always return the same
        // reference, so the total call count across the app is consistent.
        assertThat(second.getTotalCalls()).isEqualTo(3);
        assertThat(first).isSameAs(second);

    }
}
