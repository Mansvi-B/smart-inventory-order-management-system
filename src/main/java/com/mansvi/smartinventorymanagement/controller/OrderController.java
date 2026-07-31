package com.mansvi.smartinventorymanagement.controller;

import com.mansvi.smartinventorymanagement.entity.Order;
import com.mansvi.smartinventorymanagement.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        return orderService.placeOrder(order);
    }
}