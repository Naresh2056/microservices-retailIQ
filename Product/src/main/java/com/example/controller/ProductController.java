package com.example.controller;

import com.example.entity.Product;
import com.example.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.List;

@RestController
@RequestMapping("/product")
@Tag(name = "Product Controller")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @Operation(summary = "Add Product")
    public Product add(@RequestBody @Valid Product product) {
        return service.save(product);
    }

    @GetMapping("/find/{id}")
    @Operation(summary = "Find Product by ID")
    public Product get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/fetchAll")
    @Operation(summary = "Fetch All Products")
    public List<Product> fetchAll() {
        return service.getAllProducts();
    }

    @GetMapping("/fetchAllPaginated")
    @Operation(summary = "Fetch Products Paginated")
    public Page<Product> getAll(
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
    @Operation(summary = "Update Product")
    public Product update(@PathVariable Long id,
                          @RequestBody @Valid Product product) {
        return service.update(id,
                product.getSku(),
                product.getName(),
                product.getCategory(),
                product.getAttributes());
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete Product")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Product deleted successfully";
    }

    @GetMapping("/exists/{sku}")
    @Operation(summary = "Check if Product exists by SKU")
    public Boolean existsBySku(@PathVariable String sku) {
        return service.getAllProducts().stream()
                .anyMatch(p -> p.getSku().equalsIgnoreCase(sku));
    }
}