package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.cart.request.CartRequest;
import com.eshop.dto.cart.response.CartResponse;
import com.eshop.model.Cart;

@Mapper
public interface CartMapper {
    CartResponse toResponse(Cart entity);
    Cart toEntity(CartRequest dto);
    void updateFromDto(CartRequest dto, @MappingTarget Cart entity);
}