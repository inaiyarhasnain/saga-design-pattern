package com.order_service.controller;

import com.order_service.constant.OrderStatus;
import com.order_service.entity.Order;
import com.order_service.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    // Create Order
    @PostMapping
    public Order createOrder(
            @RequestBody Order order) {

        order.setOrderStatus(OrderStatus.CREATED);

        return repository.save(order);

    }

    // Update Order Status
    @PutMapping("/{id}/status")
    public Order updateOrder(
            @PathVariable Long orderId,
            @RequestParam OrderStatus status) {

        Order order = repository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        order.setOrderStatus(status);

        return repository.save(order);
    }

}
