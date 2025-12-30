package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.mapper.UserRoleMapper;
import com.eshop.model.UserRole;
import com.eshop.dto.userrole.request.UserRoleRequest;
import com.eshop.dto.userrole.response.UserRoleResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class UserRoleService {
    private final UserRoleMapper mapper;

    

    public List<UserRoleResponse> findAll() {
        return mapper.findAll()
                     .stream()
                     .map(this::toResponse)
                     .collect(Collectors.toList());
    }

    public Optional<UserRoleResponse> findById(Long id) {
        return Optional.ofNullable(mapper.findById(id)).map(this::toResponse);
    }

    public UserRoleResponse save(UserRoleRequest request) {
        UserRole entity = toEntity(request);
        mapper.insert(entity);
        return toResponse(entity);
    }

    public UserRoleResponse update(Long id, UserRoleRequest request) {
        UserRole existingEntity = mapper.findById(id);
        if (existingEntity == null) {
            throw new RuntimeException("UserRole not found with id " + id);
        }
        updateEntity(existingEntity, request);
        mapper.update(existingEntity);
        return toResponse(existingEntity);
    }

    public void delete(Long id) {
        mapper.delete(id);
    }

    private UserRoleResponse toResponse(UserRole entity) {
        // Implement mapping logic here
        return new UserRoleResponse();
    }

    private UserRole toEntity(UserRoleRequest request) {
        // Implement mapping logic here
        return new UserRole();
    }

    private void updateEntity(UserRole entity, UserRoleRequest request) {
        // Implement update logic here
    }
}