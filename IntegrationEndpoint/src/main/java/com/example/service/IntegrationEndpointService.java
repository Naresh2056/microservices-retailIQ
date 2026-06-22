package com.example.service;

import com.example.dto.NotificationRequestDTO;
import com.example.entity.IntegrationEndpoint;
import com.example.exception.ResourceNotFoundException;
import com.example.feign.NotificationFeignClient;
import com.example.repository.IntegrationEndpointRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IntegrationEndpointService {

    private final IntegrationEndpointRepository repository;
    private final NotificationFeignClient notificationFeignClient;

    // Constructor injection (no @Autowired needed)
    public IntegrationEndpointService(IntegrationEndpointRepository repository,
                                      NotificationFeignClient notificationFeignClient) {
        this.repository = repository;
        this.notificationFeignClient = notificationFeignClient;
    }

    public IntegrationEndpoint save(IntegrationEndpoint endpoint) {
        return repository.save(endpoint);
    }

    public IntegrationEndpoint update(IntegrationEndpoint endpoint) {
        return repository.save(endpoint);
    }

    public IntegrationEndpoint getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "IntegrationEndpoint not found with id: " + id));
    }

    public List<IntegrationEndpoint> getAll() {
        return repository.findAll();
    }

    public Page<IntegrationEndpoint> getAllWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }

    public IntegrationEndpoint delete(Long id) {
        IntegrationEndpoint endpoint = getById(id);
        repository.deleteById(id);
        return endpoint;
    }
}