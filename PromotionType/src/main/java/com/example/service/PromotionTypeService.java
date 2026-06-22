package com.example.service;

import com.example.entity.PromotionType;
import com.example.repository.PromotionTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class PromotionTypeService {

    private final PromotionTypeRepository repository;

    public PromotionTypeService(PromotionTypeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public PromotionType save(PromotionType promotionType) {
        return repository.save(promotionType);
    }

    public PromotionType getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("PromotionType not found: " + id));
    }

    public List<PromotionType> getAllPromotionTypes() {
        return repository.findAll();
    }

    public Page<PromotionType> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}