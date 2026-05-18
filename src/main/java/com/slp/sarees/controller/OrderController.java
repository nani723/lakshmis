package com.slp.sarees.controller;

import com.slp.sarees.model.Order;
import com.slp.sarees.model.OrderItem;
import com.slp.sarees.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order order, @RequestBody List<OrderItem> items) {
        // Note: In a real app, we would use a wrapper object for the request body
        Order placedOrder = orderService.placeOrder(order, items);
        return ResponseEntity.ok(placedOrder);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {
        return orderService.getOrdersByUserId(userId);
    }
}
