package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.CartItemRepository;
import com.eshop.mapper.CartItemMapper;
import com.eshop.model.CartItem;
import com.eshop.dto.cartitem.request.CartItemRequest;
import com.eshop.dto.cartitem.response.CartItemResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class CartItemService {

    private final CartItemRepository repository;
    private final CartItemMapper mapper;

    
    
    public List<CartItemResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<CartItemResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public CartItemResponse save(CartItemRequest request) {
        CartItem entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public CartItemResponse update(Long id, CartItemRequest request) {
        CartItem existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CartItem not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        CartItem savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}