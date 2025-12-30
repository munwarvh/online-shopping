package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}