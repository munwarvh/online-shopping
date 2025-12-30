package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.ProductRepository;
import com.eshop.mapper.ProductMapper;
import com.eshop.model.Product;
import com.eshop.dto.product.request.ProductRequest;
import com.eshop.dto.product.response.ProductResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    
    
    public List<ProductResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<ProductResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public ProductResponse save(ProductRequest request) {
        Product entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Product savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}