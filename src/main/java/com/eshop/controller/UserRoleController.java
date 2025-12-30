package com.eshop.controller;

import org.springframework.web.bind.annotation.*;
import com.eshop.service.UserRoleService;
import com.eshop.dto.userrole.request.UserRoleRequest;
import com.eshop.dto.userrole.response.UserRoleResponse;

import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor

@RequestMapping("/api/userrole")
public class UserRoleController {

    private final UserRoleService service;


    @GetMapping
    public List<UserRoleResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<UserRoleResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public UserRoleResponse create(@RequestBody UserRoleRequest request) {
        return service.save(request);
    }

    @PutMapping("/{id}")
    public UserRoleResponse update(
            @PathVariable Long id,
            @RequestBody UserRoleRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}