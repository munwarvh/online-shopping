package com.eshop.dto.shippingaddress.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import com.eshop.model.Order;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShippingAddressRequest {
    private String streetAddress;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private Order order;


}