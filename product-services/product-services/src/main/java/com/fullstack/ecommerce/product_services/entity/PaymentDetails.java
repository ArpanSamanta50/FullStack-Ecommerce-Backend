package com.fullstack.ecommerce.product_services.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "payment_details")
public class PaymentDetails {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String paymentStatus;

        private String paymentMethod;

        private String razorPaymentLinkId;

        private String razorPaymentLinkReferenceId;

        private String razorPaymentLinkStatus;

        private String razorPaymentId;

        @OneToOne(mappedBy = "paymentDetails")
        private OrderEntity Orders;


}
