package com.mansvi.smartinventorymanagement.repository;

import com.mansvi.smartinventorymanagement.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}