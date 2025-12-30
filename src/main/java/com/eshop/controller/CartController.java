package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.CartService;
import com.eshop.dto.cart.request.CartRequest;
import com.eshop.dto.cart.response.CartResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/cart")
public class CartController {

    private final CartService service;


    @GetMapping
    public List<CartResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<CartResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public CartResponse create(@RequestBody CartRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public CartResponse update(
            @PathVariable Long id,
            @RequestBody CartRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}