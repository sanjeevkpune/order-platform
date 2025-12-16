package com.example.orderservice.service;

import com.example.orderservice.model.OrderEntity;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderAppService {

    private final OrderRepository repository;

    public OrderAppService(OrderRepository repository) {
        this.repository = repository;
    }

    public OrderEntity createOrder(Long productId, Integer qty) {
        OrderEntity order = new OrderEntity();
        order.setProductId(productId);
        order.setQuantity(qty);
        order.setStatus("CREATED");
        return repository.save(order);
    }

    public Optional<OrderEntity> getOrder(Long id) {
        return repository.findById(id);
    }
}