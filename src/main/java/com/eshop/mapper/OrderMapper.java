package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.order.request.OrderRequest;
import com.eshop.dto.order.response.OrderResponse;
import com.eshop.model.Order;

@Mapper
public interface OrderMapper {
    OrderResponse toResponse(Order entity);
    Order toEntity(OrderRequest dto);
    void updateFromDto(OrderRequest dto, @MappingTarget Order entity);
}