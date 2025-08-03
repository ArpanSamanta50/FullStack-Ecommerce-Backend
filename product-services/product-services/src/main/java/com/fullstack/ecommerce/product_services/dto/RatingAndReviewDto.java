package com.fullstack.ecommerce.product_services.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import lombok.Data;

import java.util.List;

@Data
public class RatingAndReviewDto {

    private  Long id;

    private Long user_id;

    private String email;

    private Double rating;

    private String review;

    @JsonIgnore
    private ProductEntityDto productEntityDto;

}
