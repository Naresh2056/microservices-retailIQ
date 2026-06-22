package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "inventory-service", url = "http://localhost:8096")
public interface InventoryClient {

    @GetMapping("/inventory/api/findAll")
    List<InventoryDTO> findAll();

    @PutMapping("/inventory/api/update/{id}")
    Object updateInventory(@PathVariable("id") int id,
                           @RequestBody InventoryUpdateRequest dto);

    // ✅ Matches InventoryResponseDto exactly
    class InventoryDTO {
        private int inventoryId;
        private Long locationID;   // uppercase ID to match InventoryResponseDto
        private String sku;
        private int quantityOnHand;
        private int quantityReserved;
        private int safetyStock;

        public int getInventoryId() { return inventoryId; }
        public void setInventoryId(int inventoryId) { this.inventoryId = inventoryId; }

        public Long getLocationID() { return locationID; }
        public void setLocationID(Long locationID) { this.locationID = locationID; }

        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }

        public int getQuantityOnHand() { return quantityOnHand; }
        public void setQuantityOnHand(int quantityOnHand) { this.quantityOnHand = quantityOnHand; }

        public int getQuantityReserved() { return quantityReserved; }
        public void setQuantityReserved(int quantityReserved) { this.quantityReserved = quantityReserved; }

        public int getSafetyStock() { return safetyStock; }
        public void setSafetyStock(int safetyStock) { this.safetyStock = safetyStock; }
    }

    // ✅ Matches InventoryRequestDto exactly
    class InventoryUpdateRequest {
        private String sku;
        private int quantityOnHand;
        private int quantityReserved;
        private int safetyStock;
        private Long locationID;   // uppercase ID to match InventoryRequestDto

        public InventoryUpdateRequest() {}

        public InventoryUpdateRequest(String sku, int quantityOnHand, int quantityReserved,
                                      int safetyStock, Long locationID) {
            this.sku = sku;
            this.quantityOnHand = quantityOnHand;
            this.quantityReserved = quantityReserved;
            this.safetyStock = safetyStock;
            this.locationID = locationID;
        }

        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }

        public int getQuantityOnHand() { return quantityOnHand; }
        public void setQuantityOnHand(int quantityOnHand) { this.quantityOnHand = quantityOnHand; }

        public int getQuantityReserved() { return quantityReserved; }
        public void setQuantityReserved(int quantityReserved) { this.quantityReserved = quantityReserved; }

        public int getSafetyStock() { return safetyStock; }
        public void setSafetyStock(int safetyStock) { this.safetyStock = safetyStock; }

        public Long getLocationID() { return locationID; }
        public void setLocationID(Long locationID) { this.locationID = locationID; }
    }
}