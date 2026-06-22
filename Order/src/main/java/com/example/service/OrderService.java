package com.example.service;

import com.example.client.CustomerServiceClient;
import com.example.client.FulfillmentServiceClient;
import com.example.client.InventoryServiceClient;
import com.example.dto.FulfillmentRequestDTO;
import com.example.dto.OrderRequestDTO;
import com.example.dto.OrderResponseDTO;
import com.example.entity.Order;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final CustomerServiceClient customerClient;
    private final InventoryServiceClient inventoryClient;
    private final FulfillmentServiceClient fulfillmentClient;

    public OrderService(OrderRepository repository,
                        CustomerServiceClient customerClient,
                        InventoryServiceClient inventoryClient,
                        FulfillmentServiceClient fulfillmentClient) {
        this.repository = repository;
        this.customerClient = customerClient;
        this.inventoryClient = inventoryClient;
        this.fulfillmentClient = fulfillmentClient;
    }

    @Transactional
    public OrderResponseDTO createOrder(OrderRequestDTO dto) {

        // 1. Validate customer exists
        try {
            customerClient.getCustomerById(dto.getCustomerID());
        } catch (Exception e) {
            throw new ResourceNotFoundException(
                    "Customer not found with id: " + dto.getCustomerID());
        }

        // 2. Check inventory availability
        if (!inventoryClient.isAvailable(
                dto.getSku(), dto.getQuantity(), dto.getInventoryId())) {
            throw new RuntimeException(
                    "Insufficient stock for SKU: " + dto.getSku()
                            + " at inventoryId: " + dto.getInventoryId());
        }

        // 3. Deduct inventory
        inventoryClient.deductInventory(
                dto.getSku(), dto.getQuantity(), dto.getInventoryId());

        // 4. Build and save order
        Order order = new Order();
        order.setCustomerID(dto.getCustomerID());
        order.setChannel(dto.getChannel());
        order.setTotalAmount(dto.getTotalAmount());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("CREATED");
        order.setSku(dto.getSku());
        order.setQuantity(dto.getQuantity());
        order.setInventoryId(dto.getInventoryId());
        order.setDestination(dto.getDestination());

        Order savedOrder = repository.save(order);

        // 5. Auto create fulfillment (best-effort — order is saved regardless)
        try {
            FulfillmentRequestDTO fulfillmentDTO = new FulfillmentRequestDTO();
            fulfillmentDTO.setOrderID(savedOrder.getOrderID());
            fulfillmentDTO.setSourceLocationID(
                    savedOrder.getInventoryId() != null ? savedOrder.getInventoryId() : 0);
            fulfillmentDTO.setDestination(savedOrder.getDestination());

            FulfillmentRequestDTO.Item item = new FulfillmentRequestDTO.Item();
            item.setSku(savedOrder.getSku());
            item.setQuantity(savedOrder.getQuantity());
            fulfillmentDTO.setItems(List.of(item));

            fulfillmentClient.createFulfillment(fulfillmentDTO);
        } catch (Exception e) {
            System.err.println("Fulfillment auto-creation failed for order "
                    + savedOrder.getOrderID() + ": " + e.getMessage());
            // Don't rethrow — order is already saved successfully
        }

        return toResponseDTO(savedOrder);
    }

    @Transactional(readOnly = true)
    public OrderResponseDTO getOrderById(Long id) {

        Order order = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id: " + id));

        return toResponseDTO(order);
    }

    @Transactional(readOnly = true)
    public Page<OrderResponseDTO> getAllOrders(int page, int size) {
        return repository.findAll(PageRequest.of(page, size))
                .map(this::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getByCustomerID(Long customerID) {
        return repository.findByCustomerID(customerID)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getByStatus(String status) {
        return repository.findByStatus(status)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponseDTO updateOrder(int id, OrderRequestDTO dto) {

        Order order = repository.findById((long) id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id: " + id));

        // validate customer
        try {
            customerClient.getCustomerById(dto.getCustomerID());
        } catch (Exception e) {
            throw new ResourceNotFoundException(
                    "Customer not found with id: " + dto.getCustomerID());
        }

        // validate inventory
        if (!inventoryClient.isAvailable(
                dto.getSku(), dto.getQuantity(), dto.getInventoryId())) {
            throw new RuntimeException(
                    "Insufficient stock for SKU: " + dto.getSku()
                            + " at inventoryId: " + dto.getInventoryId());
        }

        order.setCustomerID(dto.getCustomerID());
        order.setChannel(dto.getChannel());
        order.setTotalAmount(dto.getTotalAmount());
        order.setSku(dto.getSku());
        order.setQuantity(dto.getQuantity());
        order.setInventoryId(dto.getInventoryId());
        order.setDestination(dto.getDestination());

        return toResponseDTO(repository.save(order));
    }

    @Transactional
    public void deleteOrder(int id) {

        Order order = repository.findById((long) id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id: " + id));

        repository.delete(order);
    }

    private OrderResponseDTO toResponseDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setOrderID(order.getOrderID());
        dto.setCustomerID(order.getCustomerID());
        dto.setChannel(order.getChannel());
        dto.setOrderDate(order.getOrderDate());
        dto.setStatus(order.getStatus());
        dto.setTotalAmount((int) order.getTotalAmount());
        dto.setSku(order.getSku());
        dto.setQuantity(order.getQuantity() != null ? order.getQuantity() : 0);
        dto.setInventoryId(order.getInventoryId() != null ? order.getInventoryId() : 0);
        dto.setDestination(order.getDestination());
        return dto;
    }
}