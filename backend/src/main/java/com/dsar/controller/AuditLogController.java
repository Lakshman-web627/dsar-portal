package com.dsar.controller;

import com.dsar.model.AuditLog;
import com.dsar.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@CrossOrigin(origins = "http://localhost:5173")
public class AuditLogController {
    @Autowired
    private AuditLogService auditLogService;

    @GetMapping
    public ResponseEntity<List<AuditLog>> getAllLogs() {
        List<AuditLog> logs = auditLogService.getAllLogs();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/request/{requestId}")
    public ResponseEntity<List<AuditLog>> getLogsByRequest(@PathVariable String requestId) {
        List<AuditLog> logs = auditLogService.getLogsByRequestId(requestId);
        return ResponseEntity.ok(logs);
    }
}
