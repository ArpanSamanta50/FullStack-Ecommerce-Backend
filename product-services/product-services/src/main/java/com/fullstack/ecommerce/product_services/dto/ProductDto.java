package com.fullstack.ecommerce.product_services.dto;

import com.fullstack.ecommerce.product_services.enums.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Data
@Getter
@Setter
public class ProductDto {


    private Long id;

    private String title;

    private String product_desc;

    private int price;

    private int discount_price;

    private int discount_percentage;

    private int quantity;

    private String band;

    private List<String> color;

    private Set<Size> size;

    private String image_url;

    private List<String> subImages;

    private String firstLevelCategory;

    private String secondLevelCategory;

    private String thirdLevelCategory;
}
