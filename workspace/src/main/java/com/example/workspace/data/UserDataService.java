package com.example.workspace.data;

import com.example.workspace.audit.AuditLogger;
import org.springframework.stereotype.Service;

/**
 * Provides access to user data and records data access events in the audit trail.
 */
@Service
public class UserDataService {

    private final AuditLogger auditLogger;

    public UserDataService() {
        this.auditLogger =  AuditLogger.getInstance();
    }

    /**
     * Returns user profile data and logs the access event.
     */
    public String getUserProfile(String userId) {
        auditLogger.log(userId, "READ_PROFILE", "user-data");
        return "Profile for user " + userId;
    }

    /**
     * Updates user profile data and logs the modification event.
     */
    public String updateUserProfile(String userId, String field) {
        auditLogger.log(userId, "UPDATE_PROFILE:" + field, "user-data");
        return "Updated " + field + " for user " + userId;
    }

    /** Returns the number of data access events recorded by this service. */
    public int getAuditCount() {
        return auditLogger.getTotalEvents();
    }
}
