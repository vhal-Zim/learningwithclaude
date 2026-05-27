package com.example.workspace.security;

import com.example.workspace.audit.AuditLogger;
import org.springframework.stereotype.Service;

/**
 * Handles user authentication and records auth events in the audit trail.
 */
@Service
public class AuthService {

    private final AuditLogger auditLogger;

    public AuthService() {
        this.auditLogger = AuditLogger.getInstance();
    }

    /** Logs the user in and records the event. */
    public String login(String userId) {
        auditLogger.log(userId, "LOGIN", "auth-service");
        return "User " + userId + " logged in";
    }

    /** Logs the user out and records the event. */
    public String logout(String userId) {
        auditLogger.log(userId, "LOGOUT", "auth-service");
        return "User " + userId + " logged out";
    }

    /** Returns the number of auth events recorded by this service. */
    public int getAuditCount() {
        return auditLogger.getTotalEvents();
    }
}
