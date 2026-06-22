package com.example.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.dto.FulfillmentRequestDTO;
import com.example.dto.FulfillmentResponseDTO;
import com.example.entity.Fulfillment;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.FulfillmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FulfillmentService {

    private final FulfillmentRepository repository;
    private final ObjectMapper objectMapper;

    // OrderClient removed — fulfillment no longer calls back to order service
    public FulfillmentService(FulfillmentRepository repository,
                              ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public FulfillmentResponseDTO create(FulfillmentRequestDTO dto) {

        // No order validation — orderID is trusted from the caller (Order service)
        Fulfillment fulfillment = new Fulfillment();
        fulfillment.setOrderID(dto.getOrderID());
        fulfillment.setSourceLocationID((long) dto.getSourceLocationID());
        fulfillment.setDestination(dto.getDestination());
        fulfillment.setStatus("PENDING");
        fulfillment.setItems(serializeItems(dto.getItems()));

        return toResponseDTO(repository.save(fulfillment));
    }

    @Transactional(readOnly = true)
    public FulfillmentResponseDTO getById(Long id) {

        Fulfillment fulfillment = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Fulfillment not found with id: " + id));

        return toResponseDTO(fulfillment);
    }

    @Transactional(readOnly = true)
    public List<FulfillmentResponseDTO> getAllInstructions() {
        return repository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<FulfillmentResponseDTO> getAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size))
                .map(this::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public List<FulfillmentResponseDTO> getByOrderID(Long orderID) {
        return repository.findByOrderID(orderID)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<FulfillmentResponseDTO> getByStatus(String status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public FulfillmentResponseDTO update(Long id, FulfillmentRequestDTO dto) {

        Fulfillment fulfillment = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Fulfillment not found with id: " + id));

        fulfillment.setOrderID(dto.getOrderID());
        fulfillment.setSourceLocationID((long) dto.getSourceLocationID());
        fulfillment.setDestination(dto.getDestination());
        fulfillment.setStatus(dto.getStatus() != null ? dto.getStatus() : fulfillment.getStatus());
        fulfillment.setItems(serializeItems(dto.getItems()));

        return toResponseDTO(repository.save(fulfillment));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Fulfillment not found with id: " + id);
        }
        repository.deleteById(id);
    }

    // -------------------------------------------------------------------------
    // HELPERS
    // -------------------------------------------------------------------------

    private String serializeItems(List<FulfillmentRequestDTO.Item> items) {
        try {
            return objectMapper.writeValueAsString(items);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize items");
        }
    }

    private List<FulfillmentResponseDTO.Item> deserializeItems(String items) {
        try {
            return objectMapper.readValue(items,
                    objectMapper.getTypeFactory()
                            .constructCollectionType(List.class,
                                    FulfillmentResponseDTO.Item.class));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to deserialize items");
        }
    }

    private FulfillmentResponseDTO toResponseDTO(Fulfillment fulfillment) {
        FulfillmentResponseDTO dto = new FulfillmentResponseDTO();
        dto.setInstructionID(Math.toIntExact(fulfillment.getInstructionID()));
        dto.setOrderID(Math.toIntExact(fulfillment.getOrderID()));
        dto.setSourceLocationID(Math.toIntExact(fulfillment.getSourceLocationID()));
        dto.setDestination(fulfillment.getDestination());
        dto.setStatus(fulfillment.getStatus());
        dto.setItems(deserializeItems(fulfillment.getItems()));
        return dto;
    }
}