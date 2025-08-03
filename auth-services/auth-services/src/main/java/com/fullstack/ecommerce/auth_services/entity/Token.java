package com.fullstack.ecommerce.auth_services.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name = "token_entity")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Token {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userid;

    private String token;

    private boolean is_logout;
}
