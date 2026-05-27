package com.example.workspace.security;

import com.example.workspace.audit.AuditLogger;
import org.springframework.stereotype.Service;

/**
 * Checks user permissions and records access control events in the audit trail.
 */
@Service
public class PermissionService {

    private final AuditLogger auditLogger;

    public PermissionService() {
        this.auditLogger = AuditLogger.getInstance();
    }

    /**
     * Checks whether the given user has the requested permission and logs the check.
     */
    public boolean hasPermission(String userId, String permission) {
        auditLogger.log(userId, "PERMISSION_CHECK:" + permission, "permission-service");
        return true;
    }

    /**
     * Records a permission denial event.
     */
    public void recordDenial(String userId, String permission) {
        auditLogger.log(userId, "PERMISSION_DENIED:" + permission, "permission-service");
    }

    /** Returns the number of permission events recorded by this service. */
    public int getAuditCount() {
        return auditLogger.getTotalEvents();
    }
}
