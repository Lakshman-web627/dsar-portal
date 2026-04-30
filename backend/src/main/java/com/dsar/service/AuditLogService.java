package com.dsar.service;

import com.dsar.model.AuditLog;
import com.dsar.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditLogService {
    @Autowired
    private AuditLogRepository auditLogRepository;

    public AuditLog logAction(String requestId, String action, String performedBy,
                              String oldStatus, String newStatus, String details) {
        AuditLog log = new AuditLog();
        log.setRequestId(requestId);
        log.setAction(action);
        log.setPerformedBy(performedBy);
        log.setOldStatus(oldStatus);
        log.setNewStatus(newStatus);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());
        return auditLogRepository.save(log);
    }

    public List<AuditLog> getAllLogs() {
        return auditLogRepository.findAll();
    }

    public List<AuditLog> getLogsByRequestId(String requestId) {
        return auditLogRepository.findByRequestId(requestId);
    }
}
