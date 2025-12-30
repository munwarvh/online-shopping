package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.orderitem.request.OrderItemRequest;
import com.eshop.dto.orderitem.response.OrderItemResponse;
import com.eshop.model.OrderItem;

@Mapper
public interface OrderItemMapper {
    OrderItemResponse toResponse(OrderItem entity);
    OrderItem toEntity(OrderItemRequest dto);
    void updateFromDto(OrderItemRequest dto, @MappingTarget OrderItem entity);
}