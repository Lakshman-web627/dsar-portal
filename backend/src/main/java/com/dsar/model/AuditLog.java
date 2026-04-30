package com.dsar.model;

import java.time.LocalDateTime;

public class AuditLog {
    private String id;
    private String requestId;
    private String action;
    private String performedBy;
    private LocalDateTime timestamp;
    private String oldStatus;
    private String newStatus;
    private String details;

    public AuditLog() {}

    public AuditLog(String id, String requestId, String action, String performedBy,
                    LocalDateTime timestamp, String oldStatus, String newStatus, String details) {
        this.id = id;
        this.requestId = requestId;
        this.action = action;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.details = details;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getPerformedBy() { return performedBy; }
    public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getOldStatus() { return oldStatus; }
    public void setOldStatus(String oldStatus) { this.oldStatus = oldStatus; }

    public String getNewStatus() { return newStatus; }
    public void setNewStatus(String newStatus) { this.newStatus = newStatus; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
