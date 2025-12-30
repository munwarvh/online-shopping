package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.PaymentRepository;
import com.eshop.mapper.PaymentMapper;
import com.eshop.model.Payment;
import com.eshop.dto.payment.request.PaymentRequest;
import com.eshop.dto.payment.response.PaymentResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class PaymentService {

    private final PaymentRepository repository;
    private final PaymentMapper mapper;

    
    
    public List<PaymentResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<PaymentResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public PaymentResponse save(PaymentRequest request) {
        Payment entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public PaymentResponse update(Long id, PaymentRequest request) {
        Payment existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Payment savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}