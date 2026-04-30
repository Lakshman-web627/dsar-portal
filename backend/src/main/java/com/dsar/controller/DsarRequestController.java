package com.dsar.controller;

import com.dsar.model.DsarRequest;
import com.dsar.service.DsarRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "http://localhost:5173")
public class DsarRequestController {
    @Autowired
    private DsarRequestService requestService;

    @PostMapping
    public ResponseEntity<DsarRequest> createRequest(@RequestBody DsarRequest request, Authentication auth) {
        request.setCustomerId(auth.getName());
        DsarRequest created = requestService.createRequest(request);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<DsarRequest>> getMyRequests(Authentication auth) {
        List<DsarRequest> requests = requestService.getCustomerRequests(auth.getName());
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DsarRequest>> getAllRequests() {
        List<DsarRequest> requests = requestService.getAllRequests();
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DsarRequest> getRequest(@PathVariable String id) {
        return requestService.getRequestById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<DsarRequest> updateStatus(
            @PathVariable String id,
            @RequestBody Map<String, Object> payload,
            Authentication auth) {
        String statusStr = (String) payload.get("status");
        String notes = (String) payload.get("notes");
        DsarRequest.RequestStatus newStatus = DsarRequest.RequestStatus.valueOf(statusStr);
        DsarRequest updated = requestService.updateRequestStatus(id, newStatus, auth.getName(), notes);
        return ResponseEntity.ok(updated);
    }
}