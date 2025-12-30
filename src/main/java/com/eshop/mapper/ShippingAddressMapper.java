package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.shippingaddress.request.ShippingAddressRequest;
import com.eshop.dto.shippingaddress.response.ShippingAddressResponse;
import com.eshop.model.ShippingAddress;

@Mapper
public interface ShippingAddressMapper {
    ShippingAddressResponse toResponse(ShippingAddress entity);
    ShippingAddress toEntity(ShippingAddressRequest dto);
    void updateFromDto(ShippingAddressRequest dto, @MappingTarget ShippingAddress entity);
}