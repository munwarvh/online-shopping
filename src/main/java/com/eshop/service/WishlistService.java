package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.WishlistRepository;
import com.eshop.mapper.WishlistMapper;
import com.eshop.model.Wishlist;
import com.eshop.dto.wishlist.request.WishlistRequest;
import com.eshop.dto.wishlist.response.WishlistResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class WishlistService {

    private final WishlistRepository repository;
    private final WishlistMapper mapper;

    
    
    public List<WishlistResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<WishlistResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public WishlistResponse save(WishlistRequest request) {
        Wishlist entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public WishlistResponse update(Long id, WishlistRequest request) {
        Wishlist existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wishlist not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Wishlist savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}