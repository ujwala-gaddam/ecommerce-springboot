package com.ecommerce.springboot.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Builder
@AllArgsConstructor
public class Address {
    private String houseNo;
    private String building;
    private String landMark;
    private String street;
    private String city;
    private String district;
    private String state;
    private String country;
    private int zipCode;
}
