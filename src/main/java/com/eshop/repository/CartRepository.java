package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
}