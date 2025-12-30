package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.WishlistService;
import com.eshop.dto.wishlist.request.WishlistRequest;
import com.eshop.dto.wishlist.response.WishlistResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService service;


    @GetMapping
    public List<WishlistResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<WishlistResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public WishlistResponse create(@RequestBody WishlistRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public WishlistResponse update(
            @PathVariable Long id,
            @RequestBody WishlistRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}