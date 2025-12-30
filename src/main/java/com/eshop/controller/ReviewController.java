package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.ReviewService;
import com.eshop.dto.review.request.ReviewRequest;
import com.eshop.dto.review.response.ReviewResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/review")
public class ReviewController {

    private final ReviewService service;


    @GetMapping
    public List<ReviewResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ReviewResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ReviewResponse create(@RequestBody ReviewRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public ReviewResponse update(
            @PathVariable Long id,
            @RequestBody ReviewRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}