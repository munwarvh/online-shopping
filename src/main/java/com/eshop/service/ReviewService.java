package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.ReviewRepository;
import com.eshop.mapper.ReviewMapper;
import com.eshop.model.Review;
import com.eshop.dto.review.request.ReviewRequest;
import com.eshop.dto.review.response.ReviewResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class ReviewService {

    private final ReviewRepository repository;
    private final ReviewMapper mapper;

    
    
    public List<ReviewResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<ReviewResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public ReviewResponse save(ReviewRequest request) {
        Review entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public ReviewResponse update(Long id, ReviewRequest request) {
        Review existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Review savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}