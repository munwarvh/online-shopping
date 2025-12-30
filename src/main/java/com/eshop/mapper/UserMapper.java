package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.user.request.UserRequest;
import com.eshop.dto.user.response.UserResponse;
import com.eshop.model.User;

@Mapper
public interface UserMapper {
    UserResponse toResponse(User entity);
    User toEntity(UserRequest dto);
    void updateFromDto(UserRequest dto, @MappingTarget User entity);
}