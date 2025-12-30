package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.cartitem.request.CartItemRequest;
import com.eshop.dto.cartitem.response.CartItemResponse;
import com.eshop.model.CartItem;

@Mapper
public interface CartItemMapper {
    CartItemResponse toResponse(CartItem entity);
    CartItem toEntity(CartItemRequest dto);
    void updateFromDto(CartItemRequest dto, @MappingTarget CartItem entity);
}