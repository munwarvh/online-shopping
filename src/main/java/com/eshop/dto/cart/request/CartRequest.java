package com.eshop.dto.cart.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.eshop.model.User;
import com.eshop.model.Product;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartRequest {
    private User user;
    private List<Product> products;


}