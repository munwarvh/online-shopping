package com.eshop.dto.wishlist.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.eshop.model.User;
import com.eshop.model.Product;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WishlistRequest {
    private User user;
    private List<Product> products;


}