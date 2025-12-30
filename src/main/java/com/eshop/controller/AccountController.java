package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.AccountService;
import com.eshop.dto.account.request.AccountRequest;
import com.eshop.dto.account.response.AccountResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/account")
public class AccountController {

    private final AccountService service;


    @GetMapping
    public List<AccountResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<AccountResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public AccountResponse create(@RequestBody AccountRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public AccountResponse update(
            @PathVariable Long id,
            @RequestBody AccountRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}