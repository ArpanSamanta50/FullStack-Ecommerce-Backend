package com.fullstack.ecommerce.product_services.entity;



import com.fullstack.ecommerce.product_services.clientDtos.AddressDto;
import com.fullstack.ecommerce.product_services.clientDtos.PaymentDto;
import com.fullstack.ecommerce.product_services.enums.OrderStatus;
import jakarta.persistence.*;
import jdk.jfr.Timestamp;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "order_entity")
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long Id;

    private Long userId;

    @ManyToOne
    private Cart cart;

    private double totalPrice;

    private Integer totalDiscountedPrice;

    private LocalDateTime orderDate;

    private LocalDateTime deliveryDate;

    private Long addressId;

    @OneToOne
    private PaymentDetails paymentDetails;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status")
    private OrderStatus orderStatus;

    private Integer totalItems;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
