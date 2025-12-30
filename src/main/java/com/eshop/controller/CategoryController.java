package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.CategoryService;
import com.eshop.dto.category.request.CategoryRequest;
import com.eshop.dto.category.response.CategoryResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/category")
public class CategoryController {

    private final CategoryService service;


    @GetMapping
    public List<CategoryResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<CategoryResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public CategoryResponse create(@RequestBody CategoryRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public CategoryResponse update(
            @PathVariable Long id,
            @RequestBody CategoryRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}