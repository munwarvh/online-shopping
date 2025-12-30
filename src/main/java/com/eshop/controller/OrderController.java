package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.OrderService;
import com.eshop.dto.order.request.OrderRequest;
import com.eshop.dto.order.response.OrderResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/order")
public class OrderController {

    private final OrderService service;


    @GetMapping
    public List<OrderResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<OrderResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public OrderResponse create(@RequestBody OrderRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public OrderResponse update(
            @PathVariable Long id,
            @RequestBody OrderRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}