package com.fullstack.ecommerce.product_services.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import com.fullstack.ecommerce.product_services.enums.Size;

import lombok.Data;


@Data
public class CartItemDto {


    private Long Id;

    private CartDto cartDto;

    private Long userId;

    private ProductEntityDto productEntityDto;

    private Size size;

    private Integer quantity;

    private Double price;

    private Double totalPrice;
}
