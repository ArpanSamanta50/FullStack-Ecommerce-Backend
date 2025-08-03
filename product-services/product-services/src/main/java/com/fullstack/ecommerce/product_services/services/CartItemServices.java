package com.fullstack.ecommerce.product_services.services;


import com.fullstack.ecommerce.product_services.dto.CartDto;
import com.fullstack.ecommerce.product_services.dto.CartItemDto;
import com.fullstack.ecommerce.product_services.dto.ProductEntityDto;
import com.fullstack.ecommerce.product_services.entity.Cart;
import com.fullstack.ecommerce.product_services.entity.CartItem;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;

public interface CartItemServices {

    public CartItemDto createCartItem(CartItemDto cartItemDto);

    public CartItemDto updateCartItem( CartItemDto cartItemDto);

    public CartItemDto findCartItem(Long cartItemId, Long userId);

    public void removeCartItem(Long userId,Long cartItem);

    public CartItemDto findCartItemById(Long cartItemId);

    public ProductEntityDto getProductFromCartItem(CartItemDto cartItemDto);
}
