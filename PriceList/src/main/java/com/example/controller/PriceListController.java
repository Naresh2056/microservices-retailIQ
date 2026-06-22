package com.example.controller;

import com.example.entity.PriceList;
import com.example.service.PriceListService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.List;

@RestController
@RequestMapping("/pricelist")
@Tag(name = "PriceList Controller")
public class PriceListController {

    private final PriceListService service;

    public PriceListController(PriceListService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @Operation(summary = "Add PriceList")
    public PriceList add(@RequestBody PriceList priceList) {
        return service.save(priceList);
    }

    @GetMapping("/find/{id}")
    @Operation(summary = "Find PriceList by ID")
    public PriceList get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/fetchAll")
    @Operation(summary = "Fetch All PriceLists")
    public List<PriceList> fetchAll() {
        return service.getAllPriceLists();
    }

    @GetMapping("/findByProductId/{productId}")
    @Operation(summary = "Find PriceList by Product ID")
    public List<PriceList> findByProductId(@PathVariable Long productId) {
        return service.getByProductId(productId);
    }

    @GetMapping("/fetchAllPaginated")
    @Operation(summary = "Fetch PriceLists Paginated")
    public Page<PriceList> getAll(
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
    @Operation(summary = "Update PriceList")
    public PriceList update(@PathVariable Long id,
                            @RequestBody PriceList priceList) {
        return service.update(id, priceList);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete PriceList")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "PriceList deleted successfully";
    }
}