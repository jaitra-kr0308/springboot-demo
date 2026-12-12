package com.autopilot.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class ApiController {

    private final Map<Long, Map<String, Object>> items = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    public ApiController() {
        long id = seq.getAndIncrement();
        items.put(id, Map.of("id", id, "name", "AutoPilot Demo Item", "status", "ACTIVE"));
    }

    @GetMapping("/")
    public Map<String, Object> root() {
        return Map.of("service", "autopilot-springboot-demo", "status", "UP", "timestamp", Instant.now().toString());
    }

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from AutoPilot Spring Boot Demo!");
    }

    @GetMapping("/api/status")
    public Map<String, Object> status() {
        return Map.of("status", "UP", "itemsCount", items.size(), "timestamp", Instant.now().toString());
    }

    @GetMapping("/api/items")
    public Collection<Map<String, Object>> list() {
        return items.values();
    }

    @PostMapping("/api/items")
    public ResponseEntity<Map<String, Object>> create(@RequestBody Map<String, String> body) {
        long id = seq.getAndIncrement();
        Map<String, Object> item = Map.of(
                "id", id,
                "name", body.getOrDefault("name", "Untitled"),
                "status", body.getOrDefault("status", "ACTIVE")
        );
        items.put(id, item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @DeleteMapping("/api/items/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        return items.remove(id) != null ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
