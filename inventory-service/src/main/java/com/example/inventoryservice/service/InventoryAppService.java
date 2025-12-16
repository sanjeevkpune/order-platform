package com.example.inventoryservice.service;

import com.example.inventoryservice.model.InventoryEntity;
import com.example.inventoryservice.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InventoryAppService {

    private final InventoryRepository repository;

    public InventoryAppService(InventoryRepository repository) {
        this.repository = repository;
    }

    public boolean reserveStock(Long productId, Integer qty) {
        Optional<InventoryEntity> inventoryOpt = repository.findByProductId(productId);

        if (inventoryOpt.isEmpty()) {
            return false;
        }

        InventoryEntity inventory = inventoryOpt.get();

        if (inventory.getAvailableQuantity() < qty) {
            return false;
        }

        inventory.setAvailableQuantity(inventory.getAvailableQuantity() - qty);
        repository.save(inventory);

        return true;
    }

    public InventoryEntity addStock(Long productId, Integer qty) {
        InventoryEntity inventory = repository.findByProductId(productId)
                .orElseGet(() -> {
                    InventoryEntity newInv = new InventoryEntity();
                    newInv.setProductId(productId);
                    newInv.setAvailableQuantity(0);
                    return newInv;
                });

        inventory.setAvailableQuantity(inventory.getAvailableQuantity() + qty);
        return repository.save(inventory);
    }

    public Optional<InventoryEntity> getStock(Long productId) {
        return repository.findByProductId(productId);
    }
}