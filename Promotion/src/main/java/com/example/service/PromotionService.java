package com.example.service;

import com.example.client.PromotionTypeClient;
import com.example.entity.Promotion;
import com.example.repository.PromotionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class PromotionService {

    private final PromotionRepository repository;
    private final PromotionTypeClient promotionTypeClient;

    public PromotionService(PromotionRepository repository,
                            PromotionTypeClient promotionTypeClient) {
        this.repository          = repository;
        this.promotionTypeClient = promotionTypeClient;
    }

    @Transactional
    public Promotion save(Promotion promotion) {
        if (promotion.getPromotionTypeId() != null) {
            try {
                promotionTypeClient.getPromotionTypeById(
                        promotion.getPromotionTypeId());
            } catch (Exception e) {
                throw new RuntimeException("PromotionType not found: "
                        + promotion.getPromotionTypeId());
            }
        }
        return repository.save(promotion);
    }

    public Promotion getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Promotion not found: " + id));
    }

    public List<Promotion> getAllPromotions() {
        return repository.findAll();
    }

    public Page<Promotion> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional
    public Promotion update(Long id, Promotion promotion) {
        Promotion existing = getById(id);
        existing.setName(promotion.getName());
        existing.setType(promotion.getType());
        existing.setRules(promotion.getRules());
        existing.setValidity(promotion.getValidity());
        existing.setPromotionTypeId(promotion.getPromotionTypeId());
        return existing;
    }

    @Transactional
    public void delete(Long id) {
        Promotion promotion = getById(id);
        repository.delete(promotion);
    }

    public Object getPromotionTypeById(Long id) {
        return promotionTypeClient.getPromotionTypeById(id);
    }

    public Object getAllPromotionTypes() {
        return promotionTypeClient.getAllPromotionTypes();
    }
}