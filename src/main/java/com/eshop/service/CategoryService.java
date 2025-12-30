package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.CategoryRepository;
import com.eshop.mapper.CategoryMapper;
import com.eshop.model.Category;
import com.eshop.dto.category.request.CategoryRequest;
import com.eshop.dto.category.response.CategoryResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    
    
    public List<CategoryResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<CategoryResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public CategoryResponse save(CategoryRequest request) {
        Category entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public CategoryResponse update(Long id, CategoryRequest request) {
        Category existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        Category savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}