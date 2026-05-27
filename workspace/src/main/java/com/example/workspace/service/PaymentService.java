package com.example.workspace.service;

import com.example.workspace.metrics.MetricsCollector;
import org.springframework.stereotype.Service;

/**
 * Handles payment processing operations.
 */
@Service
public class PaymentService {

    private final MetricsCollector metrics;

    public PaymentService() {
        this.metrics = MetricsCollector.getInstance();
    }

    /**
     * Processes a payment for the given order and returns a confirmation.
     */
    public String processPayment(String orderId) {
        metrics.recordCall();
        return "Payment confirmed for order " + orderId;
    }

    /**
     * Returns a metrics summary for this service.
     */
    public String getMetricsSummary() {
        return "PaymentService [" + metrics.getSummary() + "]";
    }
}
