package com.example.workspace.config;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppConfigTest {

    @Test
    void instanceIsAlwaysTheSameObject() {
        AppConfig first = AppConfig.getInstance();
        AppConfig second = AppConfig.getInstance();

        assertThat(first).isSameAs(second);
    }

    @Test
    void configReturnsExpectedValues() {
        AppConfig config = AppConfig.getInstance();

        assertThat(config.getAppName()).isEqualTo("MyApp");
        assertThat(config.getMaxConnections()).isEqualTo(10);
        assertThat(config.getTimeoutSeconds()).isEqualTo(30);
    }
}
