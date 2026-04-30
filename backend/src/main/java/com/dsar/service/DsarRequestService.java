package com.dsar.service;

import com.dsar.model.DsarRequest;
import com.dsar.repository.DsarRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DsarRequestService {
    @Autowired
    private DsarRequestRepository requestRepository;

    @Autowired
    private AuditLogService auditLogService;

    public DsarRequest createRequest(DsarRequest request) {
        request.setRequestDate(LocalDateTime.now());
        request.setStatus(DsarRequest.RequestStatus.PENDING);
        DsarRequest saved = requestRepository.save(request);

        auditLogService.logAction(
                saved.getId(),
                "REQUEST_CREATED",
                request.getCustomerId(),
                null,
                "PENDING",
                "New " + request.getType() + " request submitted"
        );
        return saved;
    }

    public Optional<DsarRequest> getRequestById(String id) {
        return requestRepository.findById(id);
    }

    public List<DsarRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<DsarRequest> getCustomerRequests(String customerId) {
        return requestRepository.findByCustomerId(customerId);
    }

    public DsarRequest updateRequestStatus(String id, DsarRequest.RequestStatus newStatus, String adminId, String notes) {
        Optional<DsarRequest> optional = requestRepository.findById(id);
        if (optional.isPresent()) {
            DsarRequest request = optional.get();
            String oldStatus = request.getStatus().toString();
            request.setStatus(newStatus);
            request.setAdminNotes(notes);
            if (newStatus == DsarRequest.RequestStatus.COMPLETED || newStatus == DsarRequest.RequestStatus.REJECTED) {
                request.setProcessedDate(LocalDateTime.now());
            }
            requestRepository.update(request);

            auditLogService.logAction(
                    id,
                    "STATUS_UPDATED",
                    adminId,
                    oldStatus,
                    newStatus.toString(),
                    notes
            );
            return request;
        }
        throw new IllegalArgumentException("Request not found: " + id);
    }
}
