package com.fullstack.ecommerce.product_services.services.impl;

import com.fullstack.ecommerce.product_services.dto.ItemToDeleteDto;
import com.fullstack.ecommerce.product_services.dto.OrderDto;
import com.fullstack.ecommerce.product_services.dto.ProductDto;
import com.fullstack.ecommerce.product_services.dto.ProductEntityDto;
import com.fullstack.ecommerce.product_services.entity.Category;
import com.fullstack.ecommerce.product_services.entity.OrderEntity;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import com.fullstack.ecommerce.product_services.enums.Size;
import com.fullstack.ecommerce.product_services.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.product_services.repository.CategoryRepository;
import com.fullstack.ecommerce.product_services.repository.OrderRepository;
import com.fullstack.ecommerce.product_services.repository.ProductRepository;
import com.fullstack.ecommerce.product_services.services.ProductServices;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.antlr.v4.runtime.misc.Array2DHashSet;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.querydsl.QPageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServicesImpl implements ProductServices {



    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;




    @Override
    public ProductEntityDto createProduct(ProductDto productDto) {

        ProductEntity productEntity=productRepository.findByTitle(productDto.getTitle()).orElse(null);

        Category topLevel=categoryRepository.findByName(productDto.getFirstLevelCategory());

        if(topLevel==null)
        {

            topLevel= Category.builder()
                    .level(1)
                    .name(productDto.getFirstLevelCategory())
                    .build();

            categoryRepository.save(topLevel);
        }

        Category secondLevel=categoryRepository.findByNameAndParent(productDto.getSecondLevelCategory(), topLevel.getName());

        if(secondLevel==null)
        {
            secondLevel = Category.builder()
                    .level(2)
                    .name(productDto.getSecondLevelCategory())
                    .parent_category(topLevel)
                    .build();

            categoryRepository.save(secondLevel);
        }


        Category thirdLevel=categoryRepository.findByNameAndParentNameAndTopParentName(productDto.getThirdLevelCategory(),
                secondLevel.getName(), topLevel.getName());

        if(thirdLevel==null)
        {

            thirdLevel = Category.builder()
                    .level(3)
                    .name(productDto.getThirdLevelCategory())
                    .parent_category(secondLevel)
                    .build();

            categoryRepository.save(thirdLevel);
        }



        if(productEntity!=null)
        {
            productEntity.setQuantity(productEntity.getQuantity()+productDto.getQuantity());

        }
        else{
            int discountPrice=0;
            if(productDto.getDiscount_price()==0)
            {
                discountPrice= (int) (productDto.getPrice()-productDto.getDiscount_percentage()*0.01);
            }
            else{
                discountPrice=productDto.getDiscount_price();
            }


            productEntity=ProductEntity.builder()
                    .title(productDto.getTitle())
                    .product_desc(productDto.getProduct_desc())
                    .price(productDto.getPrice())
                    .discount_price(discountPrice)
                    .discount_percentage(productDto.getDiscount_percentage())
                    .quantity(productDto.getQuantity())
                    .brand(productDto.getBand())
                    .sizes(productDto.getSize())
                    .color(productDto.getColor())
                    .firstLevelCategory(topLevel)
                    .secondLevelCategory(secondLevel)
                    .thirdLevelCategory(thirdLevel)
                    .image_url(productDto.getImage_url())
                    .subImages(productDto.getSubImages())
                    .brand(productDto.getBand())
                    .build();
        }

        ProductEntity savedProduct=productRepository.save(productEntity);

        categoryRepository.save(thirdLevel);



        return modelMapper.map(savedProduct, ProductEntityDto.class);
    }

    @Override
    public ProductEntityDto getProductById(Long id) {
        ProductEntity productEntity=productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("product not found by id: "+ id));

        return modelMapper.map(productEntity, ProductEntityDto.class);

    }

    @Override
    public List<ProductDto> findProductByCategory(String Category) {
        List<ProductEntity> productEntities=productRepository.findByAnyCategoryLevel(Category);

        List<ProductDto> productDtos=productEntities.stream().map(product-> modelMapper.map(product, ProductDto.class))
                .toList();
        return productDtos;
    }

    @Override
    public ProductEntityDto updateProduct(ProductDto productDto, Long productId) {


        ProductEntity product=productRepository.findById(productId).orElseThrow(
                ()-> new ResourceNotFoundException("product not found by id "+ productId)
        );

        if (productDto.getColor() != null && !productDto.getColor().isEmpty()) {
            for(String color: productDto.getColor())
            {
                if(product.getColor()==null || product.getColor().isEmpty())
                {
                    product.setColor(new ArrayList<>(productDto.getColor()));
                }
                if(!product.getColor().contains(color))
                {
                    product.getColor().add(color);
                }
            }
        }



        if(productDto.getSize()!=null && !productDto.getSize().isEmpty())
        {
            for(Size size: productDto.getSize())
            {
                if(product.getSizes()==null || product.getSizes().isEmpty())
                {

                    product.setSizes(productDto.getSize());
                }
                else if(!product.getSizes().contains(size))
                {
                    product.getSizes().add(size);
                }
            }
        }


        if(productDto.getProduct_desc()!=null && product.getProduct_desc()!= productDto.getProduct_desc())
        {
            product.setProduct_desc(productDto.getProduct_desc());
        }

        if(productDto.getBand()!=null && product.getBrand()!= productDto.getBand())
        {
            product.setProduct_desc(productDto.getBand());
        }

        if(productDto.getTitle()!=null && product.getTitle()!= productDto.getTitle())
        {
            product.setTitle(productDto.getTitle());
        }

        if(productDto.getQuantity()!=0 && product.getQuantity()!= productDto.getQuantity())
        {
            product.setQuantity(productDto.getQuantity());
        }

        if(productDto.getPrice()!=0 && product.getPrice()!= productDto.getPrice())
        {
            product.setPrice(productDto.getPrice());
        }

        if(productDto.getDiscount_percentage()!= product.getDiscount_percentage())
        {
            product.setDiscount_percentage(productDto.getDiscount_percentage());
        }

        if(productDto.getImage_url()!=null && productDto.getImage_url()!="" && productDto.getImage_url()!=product.getImage_url())
        {
            product.setImage_url(productDto.getImage_url());
        }

        if(productDto.getSubImages()!=null && !productDto.getSubImages().isEmpty())
        {
            for (String image: productDto.getSubImages())
            {
                if(product.getSubImages()==null || product.getSubImages().isEmpty())
                {
                    product.setSubImages(new ArrayList<>(productDto.getSubImages()));
                }
                else if(!product.getSubImages().contains(image))
                {
                    product.getSubImages().add(image);
                }
            }
        }


        ProductEntity savedProduct=productRepository.save(product);

        return modelMapper.map(savedProduct, ProductEntityDto.class);
    }

    public ProductEntityDto removeImages(ItemToDeleteDto item, Long productId)
    {
        ProductEntity productEntity=productRepository.findById(productId)
                .orElseThrow(()->new ResourceNotFoundException("product not found by id "+productId));

        if(!productEntity.getSubImages().isEmpty() && productEntity.getSubImages().contains(item.getValue()))
        {
            List<String> images= productEntity.getSubImages()
                    .stream().filter(image-> !image.equals(item.getValue()))
                    .toList();


            productEntity.setSubImages(images);
        }


        if(productEntity.getImage_url()!=null && productEntity.getImage_url()!="" && productEntity.getImage_url().equals(item.getValue()))
        {
            productEntity.setImage_url(null);
        }

        ProductEntity product=productRepository.save(productEntity);

        return modelMapper.map(product,ProductEntityDto.class);
    }

    @Override
    public String getCategory(Long productId) {

        Long category_id=productRepository.findThirdLevelCategoryId(productId);

        log.info("category_id", category_id);

        return categoryRepository.getCategoryName(category_id);

    }

    @Override
    public boolean deleteProduct(Long productId) {


        productRepository.deleteById(productId);
        return true;
    }

    @Override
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
    ) {


        Sort sorting = Sort.unsorted();
        if ("price_low".equalsIgnoreCase(sort)) {
            sorting = Sort.by("discountPrice").ascending();
        } else if ("price_high".equalsIgnoreCase(sort)) {
            sorting = Sort.by("discountPrice").descending();
        }

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sorting);


        Page<ProductEntity> productsPage=productRepository.filterProducts(
                firstLevelCategory,
                secondLevelCategory,
                thirdLevelCategory,
                minPrice,
                maxPrice,
                minDiscount,
                maxDiscount,
                pageable);


        List<ProductEntity> products=productsPage.getContent();
        if(colors!=null && !colors.isEmpty())
        {
             products= products.stream().filter(p->
                    colors.stream().anyMatch(color-> p.getColor().contains(color))
                    ).toList();
        }

        if (sizes != null && !sizes.isEmpty()) {
            List<Size> sizeEnums = sizes.stream()
                    .map(String::toUpperCase)
                    .map(sizeStr -> {
                        try {
                            return Size.valueOf(sizeStr);
                        } catch (IllegalArgumentException e) {
                            return null; // skip invalid sizes
                        }
                    })
                    .filter(Objects::nonNull)
                    .toList();

            products = products.stream()
                    .filter(p -> p.getSizes().stream().anyMatch(sizeEnums::contains))
                    .toList();
        }
        products=products.stream().filter(p-> p.getQuantity()>0).toList();


        int startIndex=(int )pageable.getOffset();
        int lastIndex=Math.min(pageable.getPageSize()+startIndex,products.size() );

        // ✅ Do bounds check first
        if (startIndex >= products.size()) {
            return new PageImpl<>(Collections.emptyList(), pageable, products.size());
        }

        List<ProductEntity> myCurrentProducts=products.subList(startIndex, lastIndex);

        List<ProductEntityDto> productDto=myCurrentProducts.stream().map(product->
                modelMapper.map(product, ProductEntityDto.class)
                ).toList();




        return new PageImpl<>(productDto, pageable, products.size());

    }


}