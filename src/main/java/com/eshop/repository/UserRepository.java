package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}