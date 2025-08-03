package com.fullstack.ecommerce.product_services.services;

import com.fullstack.ecommerce.product_services.dto.ItemToDeleteDto;
import com.fullstack.ecommerce.product_services.dto.OrderDto;
import com.fullstack.ecommerce.product_services.dto.ProductDto;
import com.fullstack.ecommerce.product_services.dto.ProductEntityDto;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;



public interface ProductServices {



    ProductEntityDto createProduct(ProductDto productDto);

    ProductEntityDto getProductById(Long id);

    List<ProductDto> findProductByCategory(String Category);

    ProductEntityDto updateProduct(ProductDto productDto, Long productId);

    boolean deleteProduct(Long productId);

    public Page<ProductEntityDto> getAllProducts(
            String firstLevelCategory,
            String secondLevelCategory,
            String thirdLevelCategory,
            List<String> colors,
            List<String> sizes,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            Integer maxDiscount,
            String sort,
            String stock,
            Integer pageNumber,
            Integer pageSize
    );

    public ProductEntityDto removeImages(ItemToDeleteDto item, Long productId);

    public String getCategory(Long productId);








}
