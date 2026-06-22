package com.example.service;

import com.example.client.ExceptionClient;
import com.example.client.InventoryClient;
import com.example.client.OrderClient;
import com.example.entity.ReturnAuthorization;
import com.example.repository.ReturnAuthorizationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ReturnAuthorizationService {

    @Autowired
    private ReturnAuthorizationRepository returnAuthorizationRepository;

    @Autowired
    private OrderClient orderClient;

    @Autowired
    private InventoryClient inventoryClient;

    @Autowired
    private ExceptionClient exceptionClient;

    // ✅ CREATE — validates orderId via Order service
    public ReturnAuthorization save(ReturnAuthorization rma) {

        if (rma.getOrderId() == null) {
            throw new RuntimeException("Order ID is required");
        }

        if (rma.getSku() == null || rma.getSku().isEmpty()) {
            throw new RuntimeException("SKU is required");
        }

        // ✅ Validate order exists via Feign
        try {
            Object order = orderClient.getOrderById(rma.getOrderId());
            if (order == null) {
                throw new RuntimeException("Order not found with id: " + rma.getOrderId());
            }
        } catch (Exception e) {
            throw new RuntimeException("Order not found with id: " + rma.getOrderId());
        }

        rma.setStatus("REQUESTED");

        return returnAuthorizationRepository.save(rma);
    }

    // ✅ UPDATE
    public ReturnAuthorization update(ReturnAuthorization rma) {

        ReturnAuthorization existing = returnAuthorizationRepository.findById(rma.getRmaId())
                .orElseThrow(() -> new RuntimeException("ReturnAuthorization not found"));

        existing.setOrderId(rma.getOrderId());
        existing.setSku(rma.getSku());
        existing.setReason(rma.getReason());

        return returnAuthorizationRepository.save(existing);
    }

    // ✅ FIND BY ID
    public ReturnAuthorization getById(Long id) {
        return returnAuthorizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ReturnAuthorization not found"));
    }

    // ✅ FIND ALL
    public List<ReturnAuthorization> getAll() {
        return returnAuthorizationRepository.findAll();
    }

    // ✅ PAGINATION
    public Page<ReturnAuthorization> getReturnAuthorizationsWithPagination(Pageable pageable) {
        return returnAuthorizationRepository.findAll(pageable);
    }

    // ✅ DELETE
    public void delete(Long id) {

        if (!returnAuthorizationRepository.existsById(id)) {
            throw new RuntimeException("ReturnAuthorization not found with id: " + id);
        }

        returnAuthorizationRepository.deleteById(id);
    }

    // ✅ APPROVE
    public ReturnAuthorization approve(Long id) {

        ReturnAuthorization rma = returnAuthorizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("RMA not found"));

        if (!rma.getStatus().equals("REQUESTED")) {
            throw new RuntimeException("Only REQUESTED returns can be approved");
        }

        rma.setStatus("APPROVED");

        return returnAuthorizationRepository.save(rma);
    }

    // ✅ REJECT — automatically logs exception to Exception Event service
    public ReturnAuthorization reject(Long id) {

        ReturnAuthorization rma = returnAuthorizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("RMA not found"));

        rma.setStatus("REJECTED");

        ReturnAuthorization saved = returnAuthorizationRepository.save(rma);

        // ✅ Auto-send exception event on rejection
        try {
            ExceptionClient.ExceptionRequest exceptionRequest =
                    new ExceptionClient.ExceptionRequest(
                            "RETURN_REJECTED",
                            "RMA-" + rma.getRmaId() + "-ORDER-" + rma.getOrderId(),
                            "MEDIUM"
                    );
            exceptionClient.createException(exceptionRequest);
        } catch (Exception e) {
            System.err.println("Failed to log exception event for rejected RMA "
                    + rma.getRmaId() + ": " + e.getMessage());
            // Don't rethrow — rejection already saved
        }

        return saved;
    }

    // ✅ COMPLETE — adds stock back to inventory automatically
    public ReturnAuthorization complete(Long id) {

        ReturnAuthorization rma = returnAuthorizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("RMA not found"));

        if (!rma.getStatus().equals("APPROVED")) {
            throw new RuntimeException("Only APPROVED returns can be completed");
        }

        // ✅ Find inventory record by SKU and add stock back
        try {
            List<InventoryClient.InventoryDTO> inventoryList = inventoryClient.findAll();

            InventoryClient.InventoryDTO inventoryRecord = inventoryList.stream()
                    .filter(i -> rma.getSku().equalsIgnoreCase(i.getSku()))
                    .findFirst()
                    .orElse(null);

            if (inventoryRecord != null) {
                // Add 1 back to quantityOnHand (return of 1 unit)
                InventoryClient.InventoryUpdateRequest updateRequest =
                        new InventoryClient.InventoryUpdateRequest(
                                inventoryRecord.getSku(),
                                inventoryRecord.getQuantityOnHand() + 1,  // add back 1 unit
                                Math.max(0, inventoryRecord.getQuantityReserved() - 1),
                                inventoryRecord.getSafetyStock(),
                                inventoryRecord.getLocationID()
                        );

                inventoryClient.updateInventory(inventoryRecord.getInventoryId(), updateRequest);
                System.out.println("Inventory updated for SKU: " + rma.getSku());
            } else {
                System.err.println("Inventory record not found for SKU: " + rma.getSku());
            }
        } catch (Exception e) {
            System.err.println("Failed to update inventory for RMA "
                    + rma.getRmaId() + ": " + e.getMessage());
            // Don't rethrow — complete the return anyway
        }

        rma.setStatus("COMPLETED");

        return returnAuthorizationRepository.save(rma);
    }
}