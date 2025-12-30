package com.eshop.dto.orderitem.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

import com.eshop.model.Order;
import com.eshop.model.Product;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponse {
    private Long id;
    private int quantity;
    private BigDecimal price;
    private Order order;
    private Product product;


}