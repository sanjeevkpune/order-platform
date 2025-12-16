package com.example.orderservice.controller;

import com.example.orderservice.model.OrderEntity;
import com.example.orderservice.service.OrderAppService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderAppService service;

    public OrderController(OrderAppService service) {
        this.service = service;
    }

    @PostMapping
    public OrderEntity create(@RequestParam Long productId, @RequestParam Integer qty) {
        return service.createOrder(productId, qty);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderEntity> get(@PathVariable Long id) {
        return service.getOrder(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/healthcheck")
    public String healthcheck() {
        return "OK";
    }
}