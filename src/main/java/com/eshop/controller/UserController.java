package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.UserService;
import com.eshop.dto.user.request.UserRequest;
import com.eshop.dto.user.response.UserResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/user")
public class UserController {

    private final UserService service;


    @GetMapping
    public List<UserResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<UserResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public UserResponse create(@RequestBody UserRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public UserResponse update(
            @PathVariable Long id,
            @RequestBody UserRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}