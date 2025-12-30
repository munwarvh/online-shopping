package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}