package com.example.controller;

import com.example.entity.AuditLog;
import com.example.service.AuditLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auditlog")
@Tag(name = "AuditLog Controller")
public class AuditLogController {

    private final AuditLogService service;

    public AuditLogController(AuditLogService service) {
        this.service = service;
    }

    @PostMapping("/save")
    @Operation(summary = "Save Audit Log")
    public AuditLog save(@RequestBody Map<String, String> request) {
        String action   = request.get("action");
        Long userId     = Long.parseLong(request.get("userId"));
        String username = request.get("username");
        return service.save(action, userId, username);
    }

    @GetMapping("/fetchAll")
    @Operation(summary = "Fetch All Audit Logs")
    public List<AuditLog> fetchAll() {
        return service.getAllLogs();
    }

    @GetMapping("/findByUserId/{userId}")
    @Operation(summary = "Find Audit Logs by User ID")
    public List<AuditLog> findByUserId(@PathVariable Long userId) {
        return service.getLogsByUserId(userId);
    }

    @GetMapping("/fetchAllPaginated")
    @Operation(summary = "Fetch Audit Logs with Pagination")
    public Page<AuditLog> getAll(
            @RequestParam int pgno,
            @RequestParam int size,
            @RequestParam String sorting,
            @RequestParam boolean asc) {

        Pageable pageable = PageRequest.of(
                pgno, size,
                asc ? Sort.by(sorting).ascending()
                        : Sort.by(sorting).descending());

        return service.getAll(pageable);
    }

    @DeleteMapping("/deleteByUserId/{userId}")
    @Operation(summary = "Delete Audit Logs by User ID")
    public String deleteByUserId(@PathVariable Long userId) {
        service.deleteByUserId(userId);
        return "Audit logs deleted for userId: " + userId;
    }
}