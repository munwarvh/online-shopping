package com.eshop.dto.cartitem.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.eshop.model.Cart;
import com.eshop.model.Product;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemRequest {
    private int quantity;
    private Cart cart;
    private Product product;


}