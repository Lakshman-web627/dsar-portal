package com.dsar.repository;

import com.dsar.model.DsarRequest;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class DsarRequestRepository {
    private final Map<String, DsarRequest> store = new ConcurrentHashMap<>();
    private long idCounter = 1;

    public DsarRequest save(DsarRequest request) {
        if (request.getId() == null) {
            request.setId("REQ-" + (idCounter++));
        }
        store.put(request.getId(), request);
        return request;
    }

    public Optional<DsarRequest> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<DsarRequest> findAll() {
        return new ArrayList<>(store.values());
    }

    public List<DsarRequest> findByCustomerId(String customerId) {
        return store.values().stream()
                .filter(r -> r.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    public void update(DsarRequest request) {
        store.put(request.getId(), request);
    }

    public void delete(String id) {
        store.remove(id);
    }
}
