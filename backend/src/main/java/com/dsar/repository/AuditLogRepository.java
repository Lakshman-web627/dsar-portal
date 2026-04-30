package com.dsar.repository;

import com.dsar.model.AuditLog;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class AuditLogRepository {
    private final Map<String, AuditLog> store = new ConcurrentHashMap<>();
    private long idCounter = 1;

    public AuditLog save(AuditLog log) {
        if (log.getId() == null) {
            log.setId("AUDIT-" + (idCounter++));
        }
        store.put(log.getId(), log);
        return log;
    }

    public List<AuditLog> findAll() {
        return new ArrayList<>(store.values());
    }

    public List<AuditLog> findByRequestId(String requestId) {
        return store.values().stream()
                .filter(log -> log.getRequestId().equals(requestId))
                .toList();
    }
}
