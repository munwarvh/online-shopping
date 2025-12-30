package com.eshop.mapper;

import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import com.eshop.model.UserRole;
@Mapper
public interface UserRoleMapper {
    UserRole findById(Long id);
    List<UserRole> findAll();
    void insert(UserRole entity);
    void update(UserRole entity);
    void delete(Long id);
}