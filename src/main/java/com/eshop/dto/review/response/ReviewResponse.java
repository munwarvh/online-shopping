package com.eshop.dto.review.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import com.eshop.model.Product;
import com.eshop.model.User;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {
    private Long id;
    private String comment;
    private int rating;
    private Product product;
    private User user;


}