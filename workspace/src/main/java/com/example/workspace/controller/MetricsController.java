package com.example.workspace.controller;

import com.example.workspace.service.InventoryService;
import com.example.workspace.service.NotificationService;
import com.example.workspace.service.PaymentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes application metrics over HTTP.
 */
@RestController
@RequestMapping("/metrics")
public class MetricsController {

    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    public MetricsController(InventoryService inventoryService,
                              PaymentService paymentService,
                              NotificationService notificationService) {
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    /**
     * Returns a summary of metrics from all services.
     * Problem: each service owns a separate MetricsCollector, so this endpoint
     * shows three disconnected views instead of one unified total.
     */
    @GetMapping("/summary")
    public String getSummary() {
        return inventoryService.getMetricsSummary() + " | "
                + paymentService.getMetricsSummary() + " | "
                + notificationService.getMetricsSummary();
    }
}
