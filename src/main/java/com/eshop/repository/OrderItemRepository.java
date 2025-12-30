package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}