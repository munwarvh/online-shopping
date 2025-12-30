package com.eshop.dto.order.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

import org.apache.catalina.User;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private BigDecimal totalAmount;
    private String status;
    private User user;
    private List<com.eshop.model.OrderItem> orderItems;


}