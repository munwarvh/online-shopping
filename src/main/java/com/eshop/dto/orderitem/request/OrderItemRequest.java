package com.eshop.dto.orderitem.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

import com.eshop.model.Order;
import com.eshop.model.Product;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemRequest {
    private int quantity;
    private BigDecimal price;
    private Order order;
    private Product product;


}