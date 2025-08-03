package com.fullstack.ecommerce.product_services.services.impl;

import com.fullstack.ecommerce.product_services.Clients.UserClient;
import com.fullstack.ecommerce.product_services.Context.UserContext;
import com.fullstack.ecommerce.product_services.clientDtos.AddressDto;
import com.fullstack.ecommerce.product_services.dto.OrderDto;
import com.fullstack.ecommerce.product_services.entity.OrderEntity;
import com.fullstack.ecommerce.product_services.enums.OrderStatus;
import com.fullstack.ecommerce.product_services.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.product_services.repository.OrderRepository;
import com.fullstack.ecommerce.product_services.services.OrderService;
import com.netflix.discovery.provider.Serializer;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {


    private final ModelMapper modelMapper;
    private final OrderRepository orderRepository;
    private final UserClient userClient;

    public OrderDto createOrder(OrderDto orderDto) {

        Long userId=UserContext.getCurrentUserId();

        OrderEntity order=modelMapper.map(orderDto, OrderEntity.class);


        Double totalPrice=0.0;

        if(orderDto.getCartDto()!=null && orderDto.getCartDto().getTotalPrice()!=null)
        {
            totalPrice=orderDto.getCartDto().getTotalPrice();
        }

        order.setTotalPrice(totalPrice);

        AddressDto addressDto= userClient.getDeliverableAddress();


        order.setAddressId(addressDto.getId());
        order.setOrderStatus(OrderStatus.placed);
        order.setUserId(userId);



        OrderEntity orderEntity=orderRepository.save(order);

        return modelMapper.map(orderEntity, OrderDto.class);
    }

    @Override
    public OrderDto chooseDeliveryAddress(Long orderId, Long addressId) {

        OrderEntity orderEntity= orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id"));


        boolean isAddressExist=userClient.isAddressExist(addressId);

        if(isAddressExist)
        {
            orderEntity.setAddressId(addressId);
        }

        orderRepository.save(orderEntity);
        return modelMapper.map(orderEntity, OrderDto.class);
    }

    @Override
    public OrderDto getOrderById(Long id) {

        OrderEntity orderEntity= orderRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ id));

        return modelMapper.map(orderEntity, OrderDto.class);
    }

    @Override
    public void deleteOrderById(Long id) {
        OrderEntity orderEntity= orderRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ id));

        orderRepository.deleteById(id);
    }

    @Override
    public List<OrderDto> orderHistory() {

        Long userId= UserContext.getCurrentUserId();
        List<OrderEntity> orderEntities= orderRepository.findByUserId(userId);

        List<OrderDto> orderDtos=orderEntities
                .stream().map(order-> modelMapper.map(order, OrderDto.class))
                .toList();
                ;

        return orderDtos;
    }

    @Override
    public OrderDto placedOrder(Long orderId) {

        OrderEntity orderEntity= orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ orderId));

        orderEntity.setOrderStatus(OrderStatus.placed);
        return modelMapper.map(orderEntity, OrderDto.class);
    }

    @Override
    public OrderDto confirmedOrder(Long orderId) {

        OrderEntity orderEntity= orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ orderId));

        orderEntity.setOrderStatus(OrderStatus.confirmed);
        return modelMapper.map(orderEntity, OrderDto.class);
    }

    @Override
    public OrderDto cancelledOrder(Long orderId) {
        OrderEntity orderEntity= orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ orderId));

        orderEntity.setOrderStatus(OrderStatus.cancelled);
        return modelMapper.map(orderEntity, OrderDto.class);

    }

    @Override
    public OrderDto shippedOrder(Long orderId) {
        OrderEntity orderEntity= orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ orderId));

        orderEntity.setOrderStatus(OrderStatus.shipped);
        return modelMapper.map(orderEntity, OrderDto.class);
    }

    @Override
    public OrderDto deliveredOrder(Long orderId) {
        OrderEntity orderEntity= orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ orderId));

        orderEntity.setOrderStatus(OrderStatus.delivered);
        return modelMapper.map(orderEntity, OrderDto.class);
    }

    @Override
    public OrderDto returnedOrder(Long orderId) {
        OrderEntity orderEntity= orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order not found by id "+ orderId));

        orderEntity.setOrderStatus(OrderStatus.returned);
        return modelMapper.map(orderEntity, OrderDto.class);
    }

}
