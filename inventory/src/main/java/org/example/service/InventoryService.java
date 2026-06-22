package org.example.service;

import org.example.service.LocationServiceClient;
import org.example.dto.InventoryRequestDto;
import org.example.dto.InventoryResponseDto;
import org.example.entity.Inventory;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.InventoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    private final InventoryRepository repository;
    private final LocationServiceClient locationClient;

    public InventoryService(InventoryRepository repository,
                            LocationServiceClient locationClient) {
        this.repository = repository;
        this.locationClient = locationClient;
    }

    @Transactional
    public InventoryResponseDto create(InventoryRequestDto dto) {

        // calls Location microservice via Feign
        // if location doesn't exist, Feign throws exception
        try {
            locationClient.locationById(dto.getLocationID());
        } catch (Exception e) {
            throw new ResourceNotFoundException(
                    "Location not found: " + dto.getLocationID());
        }

        Inventory inventory = new Inventory(
                dto.getLocationID(),
                dto.getSku(),
                dto.getQuantityOnHand(),
                dto.getQuantityReserved(),
                dto.getSafetyStock()
        );

        return toResponseDTO(repository.save(inventory));
    }

    @Transactional(readOnly = true)
    public InventoryResponseDto getById(int id) {

        Inventory inventory = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id: " + id));

        return toResponseDTO(inventory);
    }

    @Transactional(readOnly = true)
    public Page<InventoryResponseDto> getAll(int page, int size) {

        return repository.findAll(PageRequest.of(page, size))
                .map(this::toResponseDTO);
    }

    @Transactional
    public InventoryResponseDto update(int id, InventoryRequestDto dto) {

        Inventory inventory = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id: " + id));

        // validate location exists via Feign call
        try {
            locationClient.locationById(dto.getLocationID());
        } catch (Exception e) {
            throw new ResourceNotFoundException(
                    "Location not found: " + dto.getLocationID());
        }

        inventory.setLocationID(dto.getLocationID());
        inventory.setSku(dto.getSku());
        inventory.setQuantityOnHand(dto.getQuantityOnHand());
        inventory.setQuantityReserved(dto.getQuantityReserved());
        inventory.setSafetyStock(dto.getSafetyStock());

        return toResponseDTO(repository.save(inventory));
    }

    @Transactional
    public void delete(int id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Inventory not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<InventoryResponseDto> fetchAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public boolean isAvailable(String sku, int quantity, int inventoryId) {

        Inventory inventory = repository.findById(inventoryId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id: " + inventoryId));

        int available = inventory.getQuantityOnHand()
                - inventory.getQuantityReserved()
                - inventory.getSafetyStock();

        return available >= quantity;
    }
    @Transactional
    public void deductInventory(String sku, int quantity, int inventoryId) {

        Inventory inventory = repository.findById(inventoryId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id: " + inventoryId));

        inventory.setQuantityOnHand(inventory.getQuantityOnHand() - quantity);
        inventory.setQuantityReserved(inventory.getQuantityReserved() + quantity);

        repository.save(inventory);
    }

    private InventoryResponseDto toResponseDTO(Inventory inventory) {
        InventoryResponseDto dto = new InventoryResponseDto();
        dto.setInventoryId(inventory.getInventoryID());
        dto.setLocationID(inventory.getLocationID());
        dto.setSku(inventory.getSku());
        dto.setQuantityOnHand(inventory.getQuantityOnHand());
        dto.setQuantityReserved(inventory.getQuantityReserved());
        dto.setSafetyStock(inventory.getSafetyStock());
        return dto;
    }
}