package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}