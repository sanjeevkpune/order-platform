package com.example.inventoryservice.controller;

import com.example.inventoryservice.model.InventoryEntity;
import com.example.inventoryservice.service.InventoryAppService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryAppService service;

    public InventoryController(InventoryAppService service) {
        this.service = service;
    }

    @PostMapping("/reserve")
    public ResponseEntity<String> reserve(@RequestParam Long productId, @RequestParam Integer qty) {
        boolean reserved = service.reserveStock(productId, qty);
        if (reserved) {
            return ResponseEntity.ok("Stock reserved");
        }
        return ResponseEntity.badRequest().body("Insufficient stock");
    }

    @PostMapping("/add")
    public InventoryEntity addStock(@RequestParam Long productId, @RequestParam Integer qty) {
        return service.addStock(productId, qty);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<InventoryEntity> getStock(@PathVariable Long productId) {
        Optional<InventoryEntity> stock = service.getStock(productId);
        return stock.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/healthcheck")
    public String healthcheck() {
        return "OK";
    }
}