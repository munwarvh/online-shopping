package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}