package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.dto.CustomerProfileDTO;
import com.example.entity.CustomerProfile;
import com.example.repository.CustomerProfileRepository;

@Service
public class CustomerProfileService {

    @Autowired
    private CustomerProfileRepository repository;

    private String calculateLoyaltyTier(int recCount) {
        if (recCount >= 20) return "PLATINUM";
        if (recCount >= 10) return "GOLD";
        return "SILVER";
    }

    public CustomerProfile addCustomerProfile(CustomerProfileDTO dto) {
        CustomerProfile profile = dto.getCustomerProfile();
        profile.setLoyaltyTier("SILVER");
        return repository.save(profile);
    }

    public CustomerProfile updateCustomerProfile(CustomerProfileDTO dto) {
        CustomerProfile incoming = dto.getCustomerProfile();
        Long id = incoming.getCustomerId();

        if (id == null || !repository.existsById(id)) return null;

        CustomerProfile existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(incoming.getName());
        existing.setEmail(incoming.getEmail());
        existing.setPreferences(incoming.getPreferences());

        if (incoming.getLoyaltyTier() != null && !incoming.getLoyaltyTier().isBlank()) {
            existing.setLoyaltyTier(incoming.getLoyaltyTier());
        }

        return repository.save(existing);
    }

    public CustomerProfile updateLoyaltyTier(Long customerId, int recCount) {
        CustomerProfile profile = repository.findById(customerId).orElse(null);
        if (profile == null) return null;
        profile.setLoyaltyTier(calculateLoyaltyTier(recCount));
        return repository.save(profile);
    }

    public String deleteCustomerProfile(Long customerId) {
        if (!repository.existsById(customerId)) {
            return "Customer with ID " + customerId + " not found.";
        }
        repository.deleteById(customerId);
        return "Customer profile deleted successfully";
    }

    public CustomerProfile findCustomerProfileById(Long customerId) {
        return repository.findById(customerId).orElse(null);
    }

    public List<CustomerProfile> getAllCustomerProfiles() {
        return repository.findAll();
    }

    public Page<CustomerProfile> getAllCustomersWithPagination(Pageable pageable) {
        return repository.findAll(pageable);
    }
}