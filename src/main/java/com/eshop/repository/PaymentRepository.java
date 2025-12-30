package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}