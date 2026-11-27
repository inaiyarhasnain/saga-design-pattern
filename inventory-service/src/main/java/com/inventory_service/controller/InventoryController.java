package com.inventory_service.controller;

import com.inventory_service.dto.InventoryRequest;
import com.inventory_service.entity.Inventory;
import com.inventory_service.repository.InventoryRepository;

import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private final InventoryRepository repository;

    public InventoryController(InventoryRepository repository) {
        this.repository = repository;
    }

    // Reserve Inventory
    @PostMapping("/reserve")
    @Transactional
    public ResponseEntity<String> reserveInventory(
            @RequestBody InventoryRequest request) {

        Inventory inventory = repository
                .findByProductCode(request.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new RuntimeException("Invalid quantity");
        }

        if (inventory.getAvailableQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient inventory");
        }

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity() - request.getQuantity()
        );

        repository.save(inventory);

        return ResponseEntity.ok("Inventory reserved successfully");
    }

    // Reverse Inventory
    @PostMapping("/reverse")
    @Transactional
    public ResponseEntity<String> reverseInventory(
            @RequestBody InventoryRequest request) {

        Inventory inventory = repository
                .findByProductCode(request.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new RuntimeException("Invalid quantity");
        }

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity() + request.getQuantity()
        );

        repository.save(inventory);

        return ResponseEntity.ok("Inventory reversed successfully");
    }
}