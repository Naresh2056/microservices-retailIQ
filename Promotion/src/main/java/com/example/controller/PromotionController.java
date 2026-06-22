package com.example.controller;

import com.example.entity.Promotion;
import com.example.service.PromotionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.List;

@RestController
@RequestMapping("/promotion")
@Tag(name = "Promotion Controller")
public class PromotionController {

    private final PromotionService service;

    public PromotionController(PromotionService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @Operation(summary = "Add Promotion")
    public Promotion add(@RequestBody @Valid Promotion promotion) {
        return service.save(promotion);
    }

    @GetMapping("/find/{id}")
    @Operation(summary = "Find Promotion by ID")
    public Promotion get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/fetchAll")
    @Operation(summary = "Fetch All Promotions")
    public List<Promotion> fetchAll() {
        return service.getAllPromotions();
    }

    @GetMapping("/fetchAllPaginated")
    @Operation(summary = "Fetch Promotions Paginated")
    public Page<Promotion> getAll(
            @RequestParam int pgno,
            @RequestParam int size,
            @RequestParam String sorting,
            @RequestParam boolean asc) {
        return service.getAll(
                PageRequest.of(pgno, size,
                        asc ? Sort.by(sorting).ascending()
                                : Sort.by(sorting).descending()));
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "Update Promotion")
    public Promotion update(@PathVariable Long id,
                            @RequestBody @Valid Promotion promotion) {
        return service.update(id, promotion);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete Promotion")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Promotion deleted successfully";
    }
}