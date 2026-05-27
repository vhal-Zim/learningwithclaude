package com.example.workspace.service;

import com.example.workspace.metrics.MetricsCollector;
import org.springframework.stereotype.Service;

/**
 * Manages product inventory operations.
 */
@Service
public class InventoryService {

    private final MetricsCollector metrics;

    public InventoryService() {
        this.metrics = MetricsCollector.getInstance();
    }

    /**
     * Returns the current stock for the given product ID.
     */
    public String checkStock(String productId) {
        metrics.recordCall();
        return "Stock for " + productId + ": 42 units";
    }

    /**
     * Returns a metrics summary for this service.
     */
    public String getMetricsSummary() {
        return "InventoryService [" + metrics.getSummary() + "]";
    }
}
