package com.example.workspace.audit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AuditLoggerTest {

    @BeforeEach
    void clearLogs(){
        AuditLogger.getInstance().clear();
    }
    @Test
    void logEntryIsRecorded() {
        AuditLogger logger = AuditLogger.getInstance();
        logger.log("alice", "LOGIN", "auth-service");

        assertThat(logger.getTotalEvents()).isEqualTo(1);
        assertThat(logger.getEntries()).hasSize(1);
        assertThat(logger.getEntries().get(0).getUser()).isEqualTo("alice");
        assertThat(logger.getEntries().get(0).getAction()).isEqualTo("LOGIN");
    }

    @Test
    void twoLoggersDontHaveIndependentEntries() {
        AuditLogger first = AuditLogger.getInstance();
        AuditLogger second = AuditLogger.getInstance();

        first.log("alice", "LOGIN", "auth-service");
        second.log("bob", "READ_PROFILE", "user-data");

        // Each logger tracks only its own events — the audit trail is fragmented.
        // After your refactor, getInstance() should return the same instance,
        // and both references would see all 2 events.
        assertThat(second.getTotalEvents()).isEqualTo(2);
    }

    @Test
    void multipleEventsAreAllRecorded() {
        AuditLogger logger = AuditLogger.getInstance();
        logger.log("alice", "LOGIN", "auth-service");
        logger.log("alice", "READ_PROFILE", "user-data");
        logger.log("alice", "GENERATE_REPORT:2024-Q1", "report-service");

        assertThat(logger.getTotalEvents()).isEqualTo(3);
        assertThat(logger.getEntries()).hasSize(3);
    }
}
