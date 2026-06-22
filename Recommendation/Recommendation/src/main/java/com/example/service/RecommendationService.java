package com.example.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.client.CustomerServiceClient;
import com.example.entity.Recommendation;
import com.example.repository.RecommendationRepository;

@Service
public class RecommendationService {

    @Autowired
    private RecommendationRepository repository;

    @Autowired
    private CustomerServiceClient customerServiceClient;

    // ── Helper: verify customer exists ─────────────────────────────────────────

    private boolean customerExists(Long customerId) {
        try {
            Boolean exists = customerServiceClient.customerExists(customerId);
            System.out.println("customerExists(" + customerId + ") = " + exists);
            return Boolean.TRUE.equals(exists);
        } catch (Exception e) {
            System.out.println("Feign error calling customerExists: "
                    + e.getMessage());
            return false;
        }
    }

    // ── Helper: update loyalty tier ────────────────────────────────────────────

    private void updateCustomerLoyaltyTier(Long customerId) {
        try {
            int recCount = repository.findByCustomerId(customerId).size();
            customerServiceClient.updateLoyaltyTier(customerId, recCount);
            System.out.println("Loyalty tier updated for customer "
                    + customerId + " recCount=" + recCount);
        } catch (Exception e) {
            System.out.println("Could not update loyalty tier: "
                    + e.getMessage());
        }
    }

    // ── Add ────────────────────────────────────────────────────────────────────

    @Transactional
    public Recommendation addRecommendation(Recommendation recommendation) {
        Long customerId = recommendation.getCustomerId();

        System.out.println("Checking if customer exists: " + customerId);

        if (!customerExists(customerId)) {
            System.out.println("Customer NOT found: " + customerId);
            return null;
        }

        System.out.println("Customer found, saving recommendation...");

        recommendation.setRecId(null);
        recommendation.setGeneratedAt(LocalDateTime.now());
        Recommendation saved = repository.save(recommendation);

        updateCustomerLoyaltyTier(customerId);

        return saved;
    }

    // ── Update ─────────────────────────────────────────────────────────────────

    @Transactional
    public Recommendation updateRecommendation(Recommendation recommendation) {
        Long id = recommendation.getRecId();
        if (id == null || !repository.existsById(id)) return null;

        Recommendation existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setCustomerId(recommendation.getCustomerId());
        existing.setSkuList(recommendation.getSkuList());
        existing.setGeneratedAt(LocalDateTime.now());

        return repository.save(existing);
    }

    // ── Delete ─────────────────────────────────────────────────────────────────

    @Transactional
    public String deleteRecommendation(Long recId) {
        if (!repository.existsById(recId)) {
            return "Recommendation with ID " + recId + " not found.";
        }

        Recommendation rec = repository.findById(recId).orElse(null);
        Long customerId = rec != null ? rec.getCustomerId() : null;

        repository.deleteById(recId);

        if (customerId != null) {
            updateCustomerLoyaltyTier(customerId);
        }

        return "Recommendation deleted successfully";
    }

    // ── Find by ID ─────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Recommendation findRecommendationById(Long recId) {
        return repository.findById(recId).orElse(null);
    }

    // ── Find by Customer ID ────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<Recommendation> findRecommendationsByCustomerId(Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    // ── Fetch All ──────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<Recommendation> getAllRecommendations() {
        return repository.findAll();
    }

    // ── Paginated ──────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Page<Recommendation> getAllRecommendationsWithPagination(
            Pageable pageable) {
        return repository.findAll(pageable);
    }

    // ── Generate ───────────────────────────────────────────────────────────────

    @Transactional
    public Recommendation generateRecommendation(Long customerId,
                                                  List<String> skuList) {
        if (!customerExists(customerId)) {
            return null;
        }

        Recommendation rec = new Recommendation();
        rec.setCustomerId(customerId);
        rec.setSkuList(skuList);
        rec.setGeneratedAt(LocalDateTime.now());
        Recommendation saved = repository.save(rec);

        updateCustomerLoyaltyTier(customerId);

        return saved;
    }
}