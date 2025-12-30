package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.ShippingAddressService;
import com.eshop.dto.shippingaddress.request.ShippingAddressRequest;
import com.eshop.dto.shippingaddress.response.ShippingAddressResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/shippingaddress")
public class ShippingAddressController {

    private final ShippingAddressService service;


    @GetMapping
    public List<ShippingAddressResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ShippingAddressResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ShippingAddressResponse create(@RequestBody ShippingAddressRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public ShippingAddressResponse update(
            @PathVariable Long id,
            @RequestBody ShippingAddressRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}