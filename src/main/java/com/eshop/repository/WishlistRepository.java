package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Wishlist;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
}