package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.CartRepository;
import com.eshop.mapper.CartMapper;
import com.eshop.model.Cart;
import com.eshop.dto.cart.request.CartRequest;
import com.eshop.dto.cart.response.CartResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class CartService {

    private final CartRepository repository;
    private final CartMapper mapper;

    
    
    public List<CartResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<CartResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public CartResponse save(CartRequest request) {
        Cart entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public CartResponse update(Long id, CartRequest request) {
        Cart existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Cart savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}