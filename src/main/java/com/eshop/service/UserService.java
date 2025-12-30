package com.eshop.service;

import org.springframework.stereotype.Service;
import com.eshop.repository.UserRepository;
import com.eshop.mapper.UserMapper;
import com.eshop.model.User;
import com.eshop.dto.user.request.UserRequest;
import com.eshop.dto.user.response.UserResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor

public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    
    
    public List<UserResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(mapper::toResponse)
                         .collect(Collectors.toList());
    }

    public Optional<UserResponse> findById(Long id) {
        return repository.findById(id).map(mapper::toResponse);
    }

    public UserResponse save(UserRequest request) {
        User entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public UserResponse update(Long id, UserRequest request) {
        User existingEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
        
        mapper.updateFromDto(request, existingEntity);
        
        User savedEntity = repository.save(existingEntity);
        return mapper.toResponse(savedEntity);
    }



    public void delete(Long id) {
        repository.deleteById(id);
    }
}