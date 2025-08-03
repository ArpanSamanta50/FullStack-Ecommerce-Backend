package com.fullstack.ecommerce.product_services.dto;

import com.fullstack.ecommerce.product_services.entity.Category;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;


@Data
public class CategoryDto {

    private Long id;

    private String name;

    private Category parent_category;

    private int level;

    private ProductEntityDto productEntityDto;

}
