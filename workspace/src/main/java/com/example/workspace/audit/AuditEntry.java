package com.example.workspace.audit;

/**
 * Immutable record of a single auditable event.
 */
public class AuditEntry {

    private final String user;
    private final String action;
    private final String resource;
    private final long timestamp;

    /** Creates a new audit entry with the current system time as timestamp. */
    public AuditEntry(String user, String action, String resource) {
        this.user = user;
        this.action = action;
        this.resource = resource;
        this.timestamp = System.currentTimeMillis();
    }

    /** Returns the user who performed the action. */
    public String getUser() { return user; }

    /** Returns the action that was performed. */
    public String getAction() { return action; }

    /** Returns the resource that was accessed or modified. */
    public String getResource() { return resource; }

    /** Returns the Unix timestamp in milliseconds when the event occurred. */
    public long getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + user + " -> " + action + " on " + resource;
    }
}
