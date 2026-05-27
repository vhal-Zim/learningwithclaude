package com.example.workspace.service;

import com.example.workspace.metrics.MetricsCollector;
import org.springframework.stereotype.Service;

/**
 * Sends notifications to users.
 */
@Service
public class NotificationService {

    private final MetricsCollector metrics;

    public NotificationService() {
        this.metrics =  MetricsCollector.getInstance();
    }

    /**
     * Sends a notification to the given user and returns a status message.
     */
    public String sendNotification(String userId) {
        metrics.recordCall();
        return "Notification sent to user " + userId;
    }

    /**
     * Records an error that occurred during notification delivery.
     */
    public void recordDeliveryFailure() {
        metrics.recordCall();
        metrics.recordError();
    }

    /**
     * Returns a metrics summary for this service.
     */
    public String getMetricsSummary() {
        return "NotificationService [" + metrics.getSummary() + "]";
    }
}
