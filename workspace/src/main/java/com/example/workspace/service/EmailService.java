package com.example.workspace.service;

import com.example.workspace.config.AppConfig;
import org.springframework.stereotype.Service;

/**
 * Sends emails using application configuration.
 */
@Service
public class EmailService {

    private final AppConfig config;

    public EmailService() {
        this.config = AppConfig.getInstance();
    }

    /**
     * Returns a summary of the current email service configuration.
     */
    public String getConfigSummary() {
        return "EmailService using config: app=" + config.getAppName()
                + ", timeout=" + config.getTimeoutSeconds() + "s";
    }
}
