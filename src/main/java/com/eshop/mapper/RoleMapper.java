package com.eshop.mapper;

import org.mapstruct.Mapper;
import com.eshop.model.Role;
import com.eshop.dto.role.request.RoleRequest;
import com.eshop.dto.role.response.RoleResponse;

import java.util.List;

@Mapper
public interface RoleMapper {
    Role findById(Long id);
    List<Role> findAll();
    void insert(Role entity);
    void update(Role entity);
    void delete(Long id);
}