package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.product.request.ProductRequest;
import com.eshop.dto.product.response.ProductResponse;
import com.eshop.model.Product;

@Mapper
public interface ProductMapper {
    ProductResponse toResponse(Product entity);
    Product toEntity(ProductRequest dto);
    void updateFromDto(ProductRequest dto, @MappingTarget Product entity);
}