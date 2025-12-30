package com.eshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.eshop.dto.payment.request.PaymentRequest;
import com.eshop.dto.payment.response.PaymentResponse;
import com.eshop.model.Payment;

@Mapper
public interface PaymentMapper {
    PaymentResponse toResponse(Payment entity);
    Payment toEntity(PaymentRequest dto);
    void updateFromDto(PaymentRequest dto, @MappingTarget Payment entity);
}