package com.eshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eshop.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}