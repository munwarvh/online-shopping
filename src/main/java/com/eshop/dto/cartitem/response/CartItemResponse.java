package com.eshop.dto.cartitem.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.eshop.model.Cart;
import com.eshop.model.Product;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemResponse {
    private Long id;
    private int quantity;
    private Cart cart;
    private Product product;


}