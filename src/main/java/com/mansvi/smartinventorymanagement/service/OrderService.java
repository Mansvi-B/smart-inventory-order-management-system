package com.mansvi.smartinventorymanagement.service;

import com.mansvi.smartinventorymanagement.entity.Order;
import com.mansvi.smartinventorymanagement.entity.Product;
import com.mansvi.smartinventorymanagement.repository.OrderRepository;
import com.mansvi.smartinventorymanagement.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.mansvi.smartinventorymanagement.exception.ResourceNotFoundException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public Order placeOrder(Order order) {

        Product product = productRepository.findById(order.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getQuantity() < order.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - order.getQuantity());

        productRepository.save(product);

        order.setProduct(product);

        return orderRepository.save(order);
    }
}