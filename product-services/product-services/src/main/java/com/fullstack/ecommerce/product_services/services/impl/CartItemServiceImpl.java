package com.fullstack.ecommerce.product_services.services.impl;

import com.fullstack.ecommerce.product_services.Clients.AuthClient;
import com.fullstack.ecommerce.product_services.Context.UserContext;
import com.fullstack.ecommerce.product_services.clientDtos.UserDto;
import com.fullstack.ecommerce.product_services.dto.CartDto;
import com.fullstack.ecommerce.product_services.dto.CartItemDto;
import com.fullstack.ecommerce.product_services.dto.ProductEntityDto;
import com.fullstack.ecommerce.product_services.entity.Cart;
import com.fullstack.ecommerce.product_services.entity.CartItem;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import com.fullstack.ecommerce.product_services.enums.Size;
import com.fullstack.ecommerce.product_services.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.product_services.repository.CartItemRepository;
import com.fullstack.ecommerce.product_services.repository.CartRepository;
import com.fullstack.ecommerce.product_services.repository.ProductRepository;
import com.fullstack.ecommerce.product_services.services.CartItemServices;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemServices {


    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final AuthClient authClient;
    private final ModelMapper modelMapper;


    @Override
    public CartItemDto createCartItem(CartItemDto cartItemDto) {

        Long user_id= UserContext.getCurrentUserId();


        CartItem existedCartItem=null;
        if(cartItemDto.getProductEntityDto()!=null && cartItemDto.getProductEntityDto().getId()!=null)
        {

            Long productId= cartItemDto.getProductEntityDto().getId();
            existedCartItem=cartItemRepository.findByProductIdAndUserIdAndSize(productId, user_id,cartItemDto.getSize()).orElse(null);
        }




        if(existedCartItem== null) {
            CartItem cartItem = new CartItem();
            if (cartItemDto.getQuantity() == null || cartItemDto.getQuantity() == 0) {
                cartItem.setQuantity(cartItemDto.getQuantity());

            } else {
                cartItem.setQuantity(cartItemDto.getQuantity());
            }



            cartItem.setPrice(cartItemDto.getPrice());
            cartItem.setUserId(user_id);
            cartItem.setTotalPrice(cartItemDto.getPrice() * cartItemDto.getQuantity());

            ProductEntity product=productRepository.findById(cartItemDto.getProductEntityDto().getId())
                    .orElse(null);
            if(product!=null)
            {
                cartItem.setProduct(product);
            }
            cartItem.setSize(cartItemDto.getSize());
            CartItem savedCartItem=cartItemRepository.save(cartItem);
            return modelMapper.map(savedCartItem, CartItemDto.class);
        }
        else if(cartItemDto.getSize() != existedCartItem.getSize())
        {
            CartItem cartItem = new CartItem();
            if (cartItemDto.getQuantity() == null || cartItemDto.getQuantity() == 0) {
                cartItem.setQuantity(cartItemDto.getQuantity());

            } else {
                cartItem.setQuantity(cartItemDto.getQuantity());
                cartItem.setPrice(cartItemDto.getPrice());
                cartItem.setUserId(user_id);
                cartItem.setTotalPrice(cartItemDto.getPrice() * cartItemDto.getQuantity());
            }
            ProductEntity product=productRepository.findById(cartItemDto.getProductEntityDto().getId())
                    .orElse(null);
            if(product!=null)
            {
                cartItem.setProduct(product);
            }
            cartItem.setSize(cartItemDto.getSize());
            CartItem savedCartItem=cartItemRepository.save(cartItem);
            return modelMapper.map(savedCartItem, CartItemDto.class);
        }
        else {
            existedCartItem.setQuantity(existedCartItem.getQuantity()+cartItemDto.getQuantity());
            existedCartItem.setTotalPrice(cartItemDto.getPrice()*(existedCartItem.getQuantity()));

            CartItem savedCartItem=cartItemRepository.save(existedCartItem);

            return modelMapper.map(savedCartItem, CartItemDto.class);
        }

    }

    @Override
    public CartItemDto updateCartItem( CartItemDto cartItemDto) {

        Long user_id= UserContext.getCurrentUserId();
        UserDto userDto =authClient.getUser(user_id);

        CartItem cartItem=cartItemRepository.findByUserIdAndId(user_id, cartItemDto.getId())
                .orElseThrow(()-> new ResourceNotFoundException("cart item not found"));

        List<Cart> cart=cartRepository.findByUserEmail(userDto.getEmail())
                .orElse(null);

        Cart myCart=null;
        if(cart!=null && !cart.isEmpty())
        {
            myCart=cart.getLast();
        }
        else{
            throw new ResourceNotFoundException("please create a cart");
        }



        if(cartItemDto.getQuantity()==0 )
        {


            myCart.setTotalPrice(myCart.getTotalPrice()
                    - cartItemDto.getPrice()*(cartItem.getQuantity()-cartItemDto.getQuantity()));

            myCart.setTotalItems(myCart.getTotalItems()
                    - (cartItem.getQuantity()-cartItemDto.getQuantity()));

            cartItemRepository.deleteByUserIdAndCartItemId(user_id,cartItemDto.getId());

            return null;
        }
        else{


            if(cartItem.getQuantity()>cartItemDto.getQuantity())
            {
                myCart.setTotalPrice(
                        myCart.getTotalPrice()
                                - cartItemDto.getPrice()*(cartItem.getQuantity()-cartItemDto.getQuantity()));

                myCart.setTotalItems(myCart.getTotalItems()
                        - (cartItem.getQuantity()-cartItemDto.getQuantity()));
            }
            else if(cartItem.getQuantity()<cartItemDto.getQuantity()){
                myCart.setTotalPrice(
                        myCart.getTotalPrice()
                        + cartItemDto.getPrice()*(cartItemDto.getQuantity()-cartItem.getQuantity())
                );

                myCart.setTotalItems(myCart.getTotalItems()
                        +(cartItemDto.getQuantity()-cartItem.getQuantity()));
            }

            cartItem.setQuantity(cartItemDto.getQuantity());
            cartItem.setTotalPrice(cartItemDto.getPrice()*cartItemDto.getQuantity());

        }
        cartRepository.save(myCart);
        CartItem savedCartItem= cartItemRepository.save(cartItem);


        return modelMapper.map(savedCartItem, CartItemDto.class);

    }

    @Override
    public CartItemDto findCartItem(Long cartItemId, Long userId) {

        CartItem cartItem=cartItemRepository.findByUserIdAndId(userId, cartItemId)
                .orElseThrow(()->new ResourceNotFoundException("cart item not found"));

        if(cartItem==null)
        {
            throw new ResourceNotFoundException("cart item not found");
        }
        return modelMapper.map(cartItem, CartItemDto.class);
    }

    @Override
    public void removeCartItem(Long userId, Long cartItem) {

        cartItemRepository.deleteByUserIdAndCartItemId(userId, cartItem);
    }

    @Override
    public CartItemDto findCartItemById(Long cartItemId) {
        return null;
    }

    public ProductEntityDto getProductFromCartItem(CartItemDto cartItemDto){

        CartItem cartItem=cartItemRepository.findById(cartItemDto.getId())
                .orElseThrow(()->new ResourceNotFoundException("cart item not exist"+ cartItemDto.getId()));

        ProductEntity product=cartItem.getProduct();



        return modelMapper.map(product, ProductEntityDto.class);
    }
}
