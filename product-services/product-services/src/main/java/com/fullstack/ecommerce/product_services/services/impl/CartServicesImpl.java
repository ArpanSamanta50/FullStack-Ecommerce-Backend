package com.fullstack.ecommerce.product_services.services.impl;

import com.fullstack.ecommerce.product_services.Clients.AuthClient;
import com.fullstack.ecommerce.product_services.Context.UserContext;
import com.fullstack.ecommerce.product_services.clientDtos.User;
import com.fullstack.ecommerce.product_services.clientDtos.UserDto;
import com.fullstack.ecommerce.product_services.dto.CartDto;
import com.fullstack.ecommerce.product_services.dto.CartItemDto;
import com.fullstack.ecommerce.product_services.entity.Cart;
import com.fullstack.ecommerce.product_services.entity.CartItem;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import com.fullstack.ecommerce.product_services.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.product_services.repository.CartItemRepository;
import com.fullstack.ecommerce.product_services.repository.CartRepository;
import com.fullstack.ecommerce.product_services.repository.ProductRepository;
import com.fullstack.ecommerce.product_services.services.CartServices;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class CartServicesImpl implements CartServices {

    private final CartRepository cartRepository;
    private final ModelMapper modelMapper;
    private final AuthClient authClient;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    @Override
    public CartDto createCart(CartDto cartDto) {

        Long userId= UserContext.getCurrentUserId();
        UserDto currentUser=authClient.getUser(userId);

        System.out.println(currentUser);
        System.out.println(userId);

        List<Cart> existingCart=cartRepository.findByUserEmail(currentUser.getEmail()).orElse(null);

        if(existingCart!=null && !existingCart.isEmpty())
        {
            return modelMapper.map(existingCart.getLast(), CartDto.class);
        }



        Cart cart=Cart
                .builder()
                .userEmail(currentUser.getEmail())
                .userId(currentUser.getId())
                .cartItems(new HashSet<>())
                .totalPrice(cartDto.getTotalPrice()==null? 0: cartDto.getTotalPrice())
                .totalDiscountedPrice(cartDto.getTotalDiscountedPrice()==null?0: cartDto.getTotalDiscountedPrice())
                .totalItems(cartDto.getTotalItems()==null? 0: cartDto.getTotalItems())
                .build();


        Double totalPrice= 0.0;
        Integer totalItemsInCart=0;

        if(cartDto.getCartItemDto() != null && !cartDto.getCartItemDto().isEmpty())
        {
            HashSet<CartItem> set=new HashSet();

            for (CartItemDto cartItemDto : cartDto.getCartItemDto()) {

                CartItem cartItem=cartItemRepository.findByUserIdAndId(userId, cartItemDto.getId())
                        .orElseThrow(()-> new ResourceNotFoundException("Cart Item Not Found"));

                if(cartItem==null)
                {
                    cartItem = new CartItem();
                    cartItem.setSize(cartItemDto.getSize());
                    cartItem.setQuantity(cartItemDto.getQuantity());
                    cartItem.setUserId(userId);
                    cartItem.setPrice(cartItemDto.getPrice());
                    cartItem.setTotalPrice(cartItemDto.getPrice() * cartItemDto.getQuantity());
                    cartItem.setCart(cart);

                    set.add(cartItem);
                    cart.setCartItems(set);
                }
                else{
                    cartItem.setCart(cart);
                    cart.getCartItems().add(cartItem);
                }


                totalPrice += cartItem.getTotalPrice();
            }
            cart.setTotalPrice(totalPrice);

        }
        Cart savedCart=cartRepository.save(cart);



        CartDto newCartDto = modelMapper.map(savedCart, CartDto.class);
        Set<CartItemDto> itemDtos = savedCart.getCartItems().stream()
                .map(item -> modelMapper.map(item, CartItemDto.class))
                .collect(Collectors.toSet());

        newCartDto.setCartItemDto(itemDtos);
        return newCartDto;

    }

    @Override
    public CartDto addItemToCart(CartItemDto cartItemDto) {
        Long userId= UserContext.getCurrentUserId();
        UserDto currentUser=authClient.getUser(userId);

        if(userId!=null) {
            List<Cart> carts = cartRepository.findByUserEmail(currentUser.getEmail()).orElse(null);

            Cart myCurrentCart=null;
            if(carts!=null && !carts.isEmpty())
            {
                myCurrentCart = carts.getLast();
            }
            else{
                throw new ResourceNotFoundException("No cart found, please create a cart");
            }
            CartItem cartItem = cartItemRepository.findById(cartItemDto.getId())
                    .orElseThrow(()-> new ResourceNotFoundException("cart Item not exist, please add this cart item"));

            myCurrentCart.getCartItems().add(cartItem);

            myCurrentCart.setTotalPrice(myCurrentCart.getTotalPrice()+
                       (cartItemDto.getPrice()*cartItemDto.getQuantity())
            );

           myCurrentCart.setTotalItems(myCurrentCart.getTotalItems()+cartItemDto.getQuantity());
           cartItem.setCart(myCurrentCart);
           Cart savedCart = cartRepository.save(myCurrentCart);



            CartDto cartDto = modelMapper.map(savedCart, CartDto.class);

            Set<CartItemDto> cartItems = savedCart.getCartItems().stream().map(

                    item -> modelMapper.map(item, CartItemDto.class)
            ).collect(Collectors.toSet());

            cartDto.setCartItemDto(cartItems);
            return cartDto;
        }

        return null;
    }

    @Override
    public CartDto getMyCart()
    {
        Long userId= UserContext.getCurrentUserId();
        UserDto currentUser=authClient.getUser(userId);


        Cart myCurrentCart=null;

        List<Cart> carts=cartRepository.findByUserEmail(currentUser.getEmail()).orElse(null);

        if(carts!=null && !carts.isEmpty())
        {
            myCurrentCart= carts.getLast();
        }
        else{
            throw new ResourceNotFoundException("cart not found for "+userId);
        }




        CartDto cartDto=modelMapper.map(myCurrentCart, CartDto.class);

        Set<CartItemDto> cartItems=myCurrentCart.getCartItems().stream().map(
                item->modelMapper.map(item, CartItemDto.class)
        ).collect(Collectors.toSet());

        cartDto.setCartItemDto(cartItems);
        return cartDto;
    }
}
