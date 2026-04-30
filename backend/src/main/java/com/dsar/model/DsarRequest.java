package com.dsar.model;

import java.time.LocalDateTime;

public class DsarRequest {
    private String id;
    private String customerId;
    private RequestType type;
    private RequestStatus status;
    private String description;
    private LocalDateTime requestDate;
    private LocalDateTime processedDate;
    private String adminNotes;

    public DsarRequest() {}

    public DsarRequest(String id, String customerId, RequestType type, RequestStatus status,
                       String description, LocalDateTime requestDate, LocalDateTime processedDate, String adminNotes) {
        this.id = id;
        this.customerId = customerId;
        this.type = type;
        this.status = status;
        this.description = description;
        this.requestDate = requestDate;
        this.processedDate = processedDate;
        this.adminNotes = adminNotes;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public RequestType getType() { return type; }
    public void setType(RequestType type) { this.type = type; }

    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDateTime requestDate) { this.requestDate = requestDate; }

    public LocalDateTime getProcessedDate() { return processedDate; }
    public void setProcessedDate(LocalDateTime processedDate) { this.processedDate = processedDate; }

    public String getAdminNotes() { return adminNotes; }
    public void setAdminNotes(String adminNotes) { this.adminNotes = adminNotes; }

    public enum RequestType {
        ACCESS, DELETE, CORRECT
    }

    public enum RequestStatus {
        PENDING, IN_PROGRESS, COMPLETED, REJECTED
    }
}