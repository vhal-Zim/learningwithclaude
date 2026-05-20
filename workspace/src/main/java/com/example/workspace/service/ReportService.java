package com.example.workspace.service;

import com.example.workspace.config.AppConfig;
import org.springframework.stereotype.Service;

/**
 * Generates reports using application configuration.
 */
@Service
public class ReportService {

    private final AppConfig config;

    public ReportService() {
        this.config = AppConfig.getInstance();
    }

    /**
     * Returns a summary of the current report service configuration.
     */
    public String getConfigSummary() {
        return "ReportService using config: app=" + config.getAppName()
                + ", maxConnections=" + config.getMaxConnections();
    }
}
