package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.OrderItemRepository;
import com.eshop.mapper.OrderItemMapper;
import com.eshop.model.OrderItem;
import com.eshop.dto.orderitem.request.OrderItemRequest;
import com.eshop.dto.orderitem.response.OrderItemResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class OrderItemService {

    private final OrderItemRepository repository;
    private final OrderItemMapper mapper;

    
    
    public List<OrderItemResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<OrderItemResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public OrderItemResponse save(OrderItemRequest request) {
        OrderItem entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public OrderItemResponse update(Long id, OrderItemRequest request) {
        OrderItem existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderItem not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        OrderItem savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}