package com.fullstack.ecommerce.product_services.services;

import com.fullstack.ecommerce.product_services.dto.OrderDto;

import java.util.List;

public interface OrderService {

    public OrderDto createOrder(OrderDto orderDto);

    public OrderDto chooseDeliveryAddress(Long orderId, Long addressId);

    public OrderDto getOrderById(Long id);

    public void deleteOrderById(Long id);

    public List<OrderDto> orderHistory();

    public OrderDto placedOrder(Long orderId);

    public OrderDto confirmedOrder(Long orderId);

    public OrderDto cancelledOrder(Long orderId);

    public OrderDto shippedOrder(Long orderId);

    public OrderDto deliveredOrder(Long orderId);

    public OrderDto returnedOrder(Long orderId);



}
