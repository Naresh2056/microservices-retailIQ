package com.example.service;

import com.example.entity.Product;
import com.example.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Product save(Product product) {
        return repository.save(product);
    }

    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id));
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Page<Product> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional
    public Product update(Long id, String sku, String name,
                          String category, String attributes) {
        Product existing = getById(id);
        existing.setSku(sku);
        existing.setName(name);
        existing.setCategory(category);
        existing.setAttributes(attributes);
        return existing;
    }

    @Transactional
    public void delete(Long id) {
        Product product = getById(id);
        repository.delete(product);
    }
}