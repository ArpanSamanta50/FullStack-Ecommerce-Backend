package com.fullstack.ecommerce.product_services.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fullstack.ecommerce.product_services.entity.CartItem;
import com.fullstack.ecommerce.product_services.entity.Category;
import com.fullstack.ecommerce.product_services.entity.OrderEntity;
import com.fullstack.ecommerce.product_services.entity.RatingAndReview;
import com.fullstack.ecommerce.product_services.enums.Size;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;


@Data
@Getter
@Setter
public class ProductEntityDto {


    private Long id;

    private String title;

    private String product_desc;

    private int price;

    private int discount_price;

    private int discount_percentage;

    private int quantity;

    private String brand;

    private String color;

    private Set<Size> sizes;

    private String image_url;

    private List<String> subImages;

    @JsonIgnore
    private List<RatingAndReview> ratingAndReviews;


    @JsonIgnore
    private CategoryDto categoryDto;

    private LocalDateTime createdAt;

    @JsonIgnore
    private List<CartItemDto> cartItemDto;


}
