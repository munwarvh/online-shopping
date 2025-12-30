package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.category.request.CategoryRequest;
import com.eshop.dto.category.response.CategoryResponse;
import com.eshop.model.Category;

@Mapper
public interface CategoryMapper {
    CategoryResponse toResponse(Category entity);
    Category toEntity(CategoryRequest dto);
    void updateFromDto(CategoryRequest dto, @MappingTarget Category entity);
}