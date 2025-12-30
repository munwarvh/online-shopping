package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.OrderItemService;
import com.eshop.dto.orderitem.request.OrderItemRequest;
import com.eshop.dto.orderitem.response.OrderItemResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/orderitem")
public class OrderItemController {

    private final OrderItemService service;


    @GetMapping
    public List<OrderItemResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<OrderItemResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public OrderItemResponse create(@RequestBody OrderItemRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public OrderItemResponse update(
            @PathVariable Long id,
            @RequestBody OrderItemRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}