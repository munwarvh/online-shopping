package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.ShippingAddress;

public interface ShippingAddressRepository extends JpaRepository<ShippingAddress, Long> {
}