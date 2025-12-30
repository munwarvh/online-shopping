package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.mapper.RoleMapper;
import com.eshop.model.Role;
import com.eshop.dto.role.request.RoleRequest;
import com.eshop.dto.role.response.RoleResponse;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class RoleService {
    private final RoleMapper mapper;


    public List<RoleResponse> findAll() {
        return mapper.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public Optional<RoleResponse> findById(Long id) {
        return Optional.ofNullable(mapper.findById(id)).map(this::toResponse);
    }

    public RoleResponse save(RoleRequest request) {
        Role entity = toEntity(request);
        mapper.insert(entity);
        return toResponse(entity);
    }

    public RoleResponse update(Long id, RoleRequest request) {
        Role existingEntity = mapper.findById(id);
        if (existingEntity == null) {
            throw new RuntimeException("Role not found with id " + id);
        }
        updateEntity(existingEntity, request);
        mapper.update(existingEntity);
        return toResponse(existingEntity);
    }

    public void delete(Long id) {
        mapper.delete(id);
    }

    private RoleResponse toResponse(Role entity) {
        // Implement mapping logic here
        return new RoleResponse();
    }

    private Role toEntity(RoleRequest request) {
        // Implement mapping logic here
        return new Role();
    }

    private void updateEntity(Role entity, RoleRequest request) {
        // Implement update logic here
    }
}