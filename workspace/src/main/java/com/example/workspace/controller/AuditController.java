package com.example.workspace.controller;

import com.example.workspace.audit.AuditLogger;
import com.example.workspace.data.ReportDataService;
import com.example.workspace.data.UserDataService;
import com.example.workspace.security.AuthService;
import com.example.workspace.security.PermissionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes the application audit trail over HTTP.
 */
@RestController
@RequestMapping("/audit")
public class AuditController {

    private final AuthService authService;
    private final PermissionService permissionService;
    private final UserDataService userDataService;
    private final ReportDataService reportDataService;

    public AuditController(AuthService authService,
                            PermissionService permissionService,
                            UserDataService userDataService,
                            ReportDataService reportDataService) {
        this.authService = authService;
        this.permissionService = permissionService;
        this.userDataService = userDataService;
        this.reportDataService = reportDataService;
    }

    /**
     * Returns the total number of audit events across all services.
     */
    @GetMapping("/count")
    public String getTotalAuditCount() {
        AuditLogger auditLogger = AuditLogger.getInstance();
        int total = auditLogger.getTotalEvents();
        return "Total audit events: " + total;
    }
}
