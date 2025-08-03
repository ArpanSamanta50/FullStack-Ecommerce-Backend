package com.fullstack.ecommerce.product_services.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fullstack.ecommerce.product_services.clientDtos.AddressDto;
import com.fullstack.ecommerce.product_services.clientDtos.PaymentDto;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import com.fullstack.ecommerce.product_services.enums.OrderStatus;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;


@Data
public class OrderDto {



    private Long Id;

    @JsonIgnore
    private CartDto cartDto;

    private double totalPrice;

    private Integer totalDiscountedPrice;

    private LocalDateTime orderDate;

    private LocalDateTime deliveryDate;

    private Long addressId;

    private PaymentDto paymentDetails;

    private OrderStatus orderStatus;

    private Integer totalItems;

    private  LocalDateTime createdAt;


}
