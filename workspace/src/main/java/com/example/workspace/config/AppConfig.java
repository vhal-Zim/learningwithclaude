package com.example.workspace.config;

/**
 * Holds application-wide configuration settings.
 */
public class AppConfig {


    private final String appName;
    private final int maxConnections;
    private final int timeoutSeconds;

    private static class AppConfigHolder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance(){
        return AppConfigHolder.INSTANCE;
    }

    /** Creates a new configuration with default values. */
    private AppConfig() {
        this.appName = "MyApp";
        this.maxConnections = 10;
        this.timeoutSeconds = 30;
    }

    /** Returns the application name. */
    public String getAppName() {
        return appName;
    }

    /** Returns the maximum number of allowed connections. */
    public int getMaxConnections() {
        return maxConnections;
    }

    /** Returns the request timeout in seconds. */
    public int getTimeoutSeconds() {
        return timeoutSeconds;
    }
}
