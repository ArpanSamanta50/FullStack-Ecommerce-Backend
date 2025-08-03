package com.fullstack.ecommerce.product_services.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Getter
@Setter
public class CartDto {

    private Long Id;

    private String userEmail;

    private Long userId;

    private Set<CartItemDto> cartItemDto;

    private Double totalPrice;

    private Integer totalItems;

    private Integer totalDiscountedPrice;

    private Integer discount;
}
