package com.example.service;

import com.example.client.ProductClient;
import com.example.entity.PriceList;
import com.example.repository.PriceListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class PriceListService {

    private final PriceListRepository repository;
    private final ProductClient productClient;

    public PriceListService(PriceListRepository repository,
                            ProductClient productClient) {
        this.repository    = repository;
        this.productClient = productClient;
    }

    @Transactional
    public PriceList save(PriceList priceList) {
        if (priceList.getProductId() != null) {
            try {
                productClient.getProductById(priceList.getProductId());
            } catch (Exception e) {
                throw new RuntimeException("Product not found with id: "
                        + priceList.getProductId());
            }
        }
        return repository.save(priceList);
    }

    public PriceList getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("PriceList not found with id: " + id));
    }

    public List<PriceList> getAllPriceLists() {
        return repository.findAll();
    }

    public List<PriceList> getByProductId(Long productId) {
        return repository.findByProductId(productId);
    }

    public Page<PriceList> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional
    public PriceList update(Long id, PriceList priceList) {
        PriceList existing = getById(id);
        existing.setCurrency(priceList.getCurrency());
        existing.setPrice(priceList.getPrice());
        existing.setEffectiveFrom(priceList.getEffectiveFrom());
        existing.setEffectiveTo(priceList.getEffectiveTo());
        existing.setProductId(priceList.getProductId());
        return existing;
    }

    @Transactional
    public void delete(Long id) {
        PriceList priceList = getById(id);
        repository.delete(priceList);
    }
}