package com.mansvi.smartinventorymanagement.repository;

import com.mansvi.smartinventorymanagement.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByQuantityLessThan(int quantity);
    List<Product> findByNameContainingIgnoreCase(String name);

}