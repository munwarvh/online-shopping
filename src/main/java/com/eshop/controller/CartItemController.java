package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.CartItemService;
import com.eshop.dto.cartitem.request.CartItemRequest;
import com.eshop.dto.cartitem.response.CartItemResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/cartitem")
public class CartItemController {

    private final CartItemService service;


    @GetMapping
    public List<CartItemResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<CartItemResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public CartItemResponse create(@RequestBody CartItemRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public CartItemResponse update(
            @PathVariable Long id,
            @RequestBody CartItemRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}