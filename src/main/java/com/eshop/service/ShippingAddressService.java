package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.ShippingAddressRepository;
import com.eshop.mapper.ShippingAddressMapper;
import com.eshop.model.ShippingAddress;
import com.eshop.dto.shippingaddress.request.ShippingAddressRequest;
import com.eshop.dto.shippingaddress.response.ShippingAddressResponse;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class ShippingAddressService {

    private final ShippingAddressRepository repository;
    private final ShippingAddressMapper mapper;


    public List<ShippingAddressResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public Optional<ShippingAddressResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public ShippingAddressResponse save(ShippingAddressRequest request) {
        ShippingAddress entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public ShippingAddressResponse update(Long id, ShippingAddressRequest request) {
        ShippingAddress existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("ShippingAddress not found with id " + id));

        mapper.updateFromDto(request, existingEntity);

        ShippingAddress savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }


    public void delete(Long id) {
        repository.deleteById(id);
    }
}