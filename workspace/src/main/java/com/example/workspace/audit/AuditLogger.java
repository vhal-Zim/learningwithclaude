package com.example.workspace.audit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Records audit events for compliance and security monitoring.
 */
public class AuditLogger {

    private static class AuditLoggerHolder{
        private static final AuditLogger INSTANCE = new AuditLogger();
    }


    private final List<AuditEntry> entries;
    private AtomicInteger totalEvents = new AtomicInteger();

    /** Creates a new logger with an empty audit trail. */
    private AuditLogger() {
        this.entries =  new CopyOnWriteArrayList<>();
    }


    // Holder pattern: lazy, thread-safe without synchronized.
    // CopyOnWriteArrayList + AtomicInteger: lock-free concurrent writes.
    public static AuditLogger getInstance(){
        return AuditLoggerHolder.INSTANCE;
    }

    /**
     * Logs an auditable event performed by the given user.
     */
    public void log(String user, String action, String resource) {
        entries.add(new AuditEntry(user, action, resource));
        totalEvents.incrementAndGet();
    }

    /** Returns an unmodifiable view of all recorded audit entries. */
    public List<AuditEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    /** Returns the total number of events recorded by this logger. */
    public int getTotalEvents() {
        return totalEvents.get();
    }

    /** Clears all recorded events. Intended for use in tests only. */
    public void clear() {
        entries.clear();
        totalEvents.set(0);
    }
}
