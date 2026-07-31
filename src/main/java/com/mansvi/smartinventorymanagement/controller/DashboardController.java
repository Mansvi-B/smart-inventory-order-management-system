package com.mansvi.smartinventorymanagement.controller;

import com.mansvi.smartinventorymanagement.dto.DashboardResponse;
import com.mansvi.smartinventorymanagement.repository.CategoryRepository;
import com.mansvi.smartinventorymanagement.repository.OrderRepository;
import com.mansvi.smartinventorymanagement.repository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final OrderRepository orderRepository;

    public DashboardController(ProductRepository productRepository,
                               CategoryRepository categoryRepository,
                               OrderRepository orderRepository) {

        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/api/dashboard")
    public DashboardResponse getDashboard() {

        return new DashboardResponse(
                productRepository.count(),
                categoryRepository.count(),
                orderRepository.count()
        );
    }
}