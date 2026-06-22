package com.example.controller;

import com.example.entity.Role;
import com.example.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.List;

@RestController
@RequestMapping("/role")
@Tag(name = "Role Controller")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @Operation(summary = "Add Role")
    public Role add(@RequestBody @Valid Role role) {
        return service.save(role);
    }

    @GetMapping("/find/{id}")
    @Operation(summary = "Get Role by ID")
    public Role get(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete Role")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Role deleted successfully";
    }

    @GetMapping("/fetchAll")
    @Operation(summary = "Fetch All Roles")
    public List<Role> fetchAll() {
        return service.getAllRoles();
    }

    @GetMapping("/fetchAllPaginated")
    @Operation(summary = "Fetch Roles with Pagination")
    public Page<Role> getAll(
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
}