package com.fullstack.ecommerce.product_services.controller;


import com.fullstack.ecommerce.product_services.dto.OrderDto;
import com.fullstack.ecommerce.product_services.entity.OrderEntity;
import com.fullstack.ecommerce.product_services.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping("/cancelOrder/{orderId}")
    public ResponseEntity<OrderDto> cancelOrder(@PathVariable Long orderId){

        OrderDto orderDto1=orderService.cancelledOrder(orderId);

        return ResponseEntity.ok(orderDto1);
    }

    @PostMapping("/deliveredOrder/{orderId}")
    public ResponseEntity<OrderDto> deliveredOrder(@PathVariable Long orderId){

        OrderDto orderDto1=orderService.deliveredOrder(orderId);

        return ResponseEntity.ok(orderDto1);
    }


    @PostMapping("/returnedOrder/{orderId}")
    public ResponseEntity<OrderDto> returnedOrder(@PathVariable Long orderId){

        OrderDto orderDto1=orderService.returnedOrder(orderId);

        return ResponseEntity.ok(orderDto1);
    }


    @GetMapping("/orderHistory")
    public ResponseEntity<List<OrderDto>> getAllOrders()
    {
       List<OrderDto> orderDtos =orderService.orderHistory();

       return ResponseEntity.ok(orderDtos);
    }
}
