package com.example.controller;

import com.example.entity.PromotionType;
import com.example.service.PromotionTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.List;

@RestController
@RequestMapping("/promotionType")
@Tag(name = "PromotionType Controller")
public class PromotionTypeController {

    private final PromotionTypeService service;

    public PromotionTypeController(PromotionTypeService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @Operation(summary = "Add PromotionType")
    public PromotionType add(@RequestBody @Valid PromotionType promotionType) {
        return service.save(promotionType);
    }

    @GetMapping("/find/{id}")
    @Operation(summary = "Find PromotionType by ID")
    public PromotionType get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/fetchAll")
    @Operation(summary = "Fetch All PromotionTypes")
    public List<PromotionType> fetchAll() {
        return service.getAllPromotionTypes();
    }

    @GetMapping("/fetchAllPaginated")
    @Operation(summary = "Fetch PromotionTypes Paginated")
    public Page<PromotionType> getAll(
            @RequestParam int pgno,
            @RequestParam int size,
            @RequestParam String sorting,
            @RequestParam boolean asc) {
        return service.getAll(
                PageRequest.of(pgno, size,
                        asc ? Sort.by(sorting).ascending()
                                : Sort.by(sorting).descending()));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete PromotionType")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "PromotionType deleted successfully";
    }
}