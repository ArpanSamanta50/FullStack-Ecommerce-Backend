package com.fullstack.ecommerce.product_services.controller;


import com.fullstack.ecommerce.product_services.dto.*;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import com.fullstack.ecommerce.product_services.services.*;
import feign.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/product")
@RequiredArgsConstructor
public class ProductController {


    private final ProductServices productServices;
    private final OrderService orderService;
    private final CartServices cartServices;
    private final CartItemServices cartItemServices;
    private final RatingAndReviewServices ratingAndReviewServices;


    @PostMapping("/createOrder")
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderDto orderDto){

        OrderDto orderDto1=orderService.createOrder(orderDto);

        return ResponseEntity.ok(orderDto1);
    }

    @PostMapping("/chooseDeliveryAddress/{orderId}/{addressId}")
    public ResponseEntity<OrderDto> chooseDeliveryAddress(@PathVariable Long orderId, @PathVariable Long addressId){

        OrderDto orderDto1=orderService.chooseDeliveryAddress(orderId, addressId);

        return ResponseEntity.ok(orderDto1);
    }

    @PostMapping("/createCart")
    public ResponseEntity<CartDto> createCart(@RequestBody CartDto cartDto)
    {
        CartDto cartDtoNew= cartServices.createCart(cartDto);

        return ResponseEntity.ok(cartDtoNew);
    }


    @PostMapping("/addItemToCart")
    public ResponseEntity<CartDto> addItemToCart(@RequestBody CartItemDto cartItemDto
    )
    {
        CartDto cartDto1=cartServices.addItemToCart(cartItemDto);

        return ResponseEntity.ok(cartDto1);
    }


    @PostMapping("/createProduct")
    public ResponseEntity<ProductEntityDto> createProduct(@RequestBody ProductDto productDto)
    {
        ProductEntityDto productEntityDto1=productServices.createProduct(productDto);

        return ResponseEntity.ok(productEntityDto1);
    }


    @PostMapping("/createCartItem")
    public ResponseEntity<CartItemDto> createCartItem(@RequestBody CartItemDto cartItemDto

                                                      )
    {

        CartItemDto cartItemDto1=cartItemServices.createCartItem(cartItemDto);

        return ResponseEntity.ok(cartItemDto1);
    }




    @PostMapping("/giveRating/{productId}/{rating}")
    public ResponseEntity<RatingAndReviewDto> giveRating(@PathVariable Double rating,
                                                         @PathVariable Long productId
                                                         )
    {
        RatingAndReviewDto ratingAndReviewDto= ratingAndReviewServices.giveRating(rating, productId);

        return ResponseEntity.ok(ratingAndReviewDto);
    }

    @PostMapping("/giveReview/{productId}")
    public ResponseEntity<RatingAndReviewDto> giveReview(@RequestBody RatingAndReviewDto ratingAndReviewDto,
                                                         @PathVariable Long productId
    )
    {
        RatingAndReviewDto ratingAndReviewDto1= ratingAndReviewServices.giveReview(ratingAndReviewDto,productId);

        return ResponseEntity.ok(ratingAndReviewDto1);
    }

    @PutMapping("/editRating/{productId}/{rating}")
    public ResponseEntity<RatingAndReviewDto> editRating(@PathVariable Double rating,
                                                         @PathVariable Long productId
    )
    {
        RatingAndReviewDto ratingAndReviewDto= ratingAndReviewServices.editRating(rating, productId);

        return ResponseEntity.ok(ratingAndReviewDto);
    }


    @PutMapping("/editReview/{productId}")
    public ResponseEntity<RatingAndReviewDto> editReview(@RequestBody RatingAndReviewDto ratingAndReviewDto,
                                                         @PathVariable Long productId
    )
    {
        RatingAndReviewDto ratingAndReviewDto1= ratingAndReviewServices.editReview(ratingAndReviewDto,productId);

        return ResponseEntity.ok(ratingAndReviewDto1);
    }


    @GetMapping("/getRating/{productId}")
    public ResponseEntity<Double> getRating(
                                                         @PathVariable Long productId
    )
    {
        Double rating=ratingAndReviewServices.getProductAverageRating(productId);

        return ResponseEntity.ok(rating);
    }


    @DeleteMapping("/cartItem/{cartId}/{userId}")
    public void deleteCartItem(
            @PathVariable Long cartId, @PathVariable Long userId
    )
    {
        cartItemServices.removeCartItem(userId, cartId);
    }


    @GetMapping("/findCartItem/{cartId}/{userId}")
    public ResponseEntity<CartItemDto> findCartItem(
            @PathVariable Long cartId, @PathVariable Long userId
    )
    {
        CartItemDto cartItemDto= cartItemServices.findCartItem(cartId, userId);
        return ResponseEntity.ok(cartItemDto);
    }


    @GetMapping("/getMyCart")
    public ResponseEntity<CartDto> getMyCart(
    )
    {
        CartDto cartDto=cartServices.getMyCart();
        return ResponseEntity.ok(cartDto);
    }



    @GetMapping("/getAllProducts")
    public ResponseEntity<Page<ProductEntityDto>> getAllProducts(
            @RequestParam(required = false) String firstLevelCategory,
            @RequestParam(required = false) String secondLevelCategory,
            @RequestParam(required = false) String thirdLevelCategory,
            @RequestParam(required = false) List<String> colors,
            @RequestParam(required = false) List<String> sizes,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice,
            @RequestParam(required = false) Integer minDiscount,
            @RequestParam(required = false) Integer maxDiscount,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String stock,
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        Page<ProductEntityDto> products = productServices.getAllProducts(
                firstLevelCategory,
                secondLevelCategory,
                thirdLevelCategory,
                colors,
                sizes,
                minPrice,
                maxPrice,
                minDiscount,
                maxDiscount,
                sort,
                stock,
                pageNumber,
                pageSize
        );
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "application/json")
                .body(products);
    }


    @PutMapping("/updateProduct/{productId}")
    public ResponseEntity<ProductEntityDto> updateProduct(@RequestBody ProductDto productDto,
                                                          @PathVariable Long productId
                                                          )
    {
        ProductEntityDto productEntityDto =productServices.updateProduct(productDto, productId);

        return ResponseEntity.ok(productEntityDto);
    }

    @GetMapping("/getProduct/{productId}")
    public ResponseEntity<ProductEntityDto> getProduct(
                                                          @PathVariable Long productId
    )
    {
        ProductEntityDto productDto =productServices.getProductById(productId);

        return ResponseEntity.ok(productDto);
    }

    @PatchMapping("/deleteImages/{productId}")
    public ResponseEntity<ProductEntityDto> deleteImages(
            @RequestBody ItemToDeleteDto item,
            @PathVariable Long productId
    )
    {
        ProductEntityDto productDto =productServices.removeImages(item, productId);

        return ResponseEntity.ok(productDto);
    }


    @GetMapping("/getCategory/{productId}")
    public ResponseEntity<String> getCategoryName(@PathVariable Long productId)
    {
        return ResponseEntity.ok(productServices.getCategory(productId));
    }


    @DeleteMapping("/deleteProduct/{productId}")
    public boolean deleteProduct(@PathVariable Long productId)
    {
        return productServices.deleteProduct(productId);
    }

    @PostMapping("/updateCartItem")
    public ResponseEntity<CartItemDto> updateCartItem(@RequestBody CartItemDto cartItemDto)
    {
        CartItemDto cartItemDto1=cartItemServices.updateCartItem(cartItemDto);

        return ResponseEntity.ok(cartItemDto1);
    }

    @PostMapping("/getProductFromCartItem")
    public ResponseEntity<ProductEntityDto> getProductFromCartItem(@RequestBody CartItemDto cartItemDto)
    {
        ProductEntityDto productEntityDto=cartItemServices.getProductFromCartItem(cartItemDto);

        return ResponseEntity.ok(productEntityDto);
    }


}
