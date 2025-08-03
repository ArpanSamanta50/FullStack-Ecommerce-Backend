package com.fullstack.ecommerce.user_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;




@Entity
@Getter
@Setter
@Builder
@Table(name = "payment_info")
@NoArgsConstructor
@AllArgsConstructor
public class PaymentInformation {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cardHolderName;

    private Long cardNumber;

    private LocalDate expiryDate;

    private Integer cvv;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private CurrentUser user;
}
