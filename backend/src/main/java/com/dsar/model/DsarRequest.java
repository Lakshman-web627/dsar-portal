package com.dsar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DsarRequest {
    private String id;
    private String customerId;
    private RequestType type;
    private RequestStatus status;
    private String description;
    private LocalDateTime requestDate;
    private LocalDateTime processedDate;
    private String adminNotes;

    public enum RequestType {
        ACCESS, DELETE, CORRECT
    }

    public enum RequestStatus {
        PENDING, IN_PROGRESS, COMPLETED, REJECTED
    }
}