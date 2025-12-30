package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.OrderRepository;
import com.eshop.mapper.OrderMapper;
import com.eshop.model.Order;
import com.eshop.dto.order.request.OrderRequest;
import com.eshop.dto.order.response.OrderResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class OrderService {

    private final OrderRepository repository;
    private final OrderMapper mapper;

    
    
    public List<OrderResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<OrderResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public OrderResponse save(OrderRequest request) {
        Order entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public OrderResponse update(Long id, OrderRequest request) {
        Order existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Order savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}