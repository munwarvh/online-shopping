package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}