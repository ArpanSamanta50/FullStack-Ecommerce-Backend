package com.fullstack.ecommerce.product_services.services;

import com.fullstack.ecommerce.product_services.dto.CartDto;
import com.fullstack.ecommerce.product_services.dto.CartItemDto;
import com.fullstack.ecommerce.product_services.entity.Cart;

public interface CartServices {

    public CartDto createCart(CartDto cartDto);

    public CartDto addItemToCart(CartItemDto cartItemDto);

    public CartDto getMyCart();
}
