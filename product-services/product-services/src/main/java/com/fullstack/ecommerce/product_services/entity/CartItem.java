package com.fullstack.ecommerce.product_services.entity;

import com.fullstack.ecommerce.product_services.enums.Size;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cart_item")
public class CartItem {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private Long userId;

    @ManyToOne
    @JoinColumn(name = "my_cart_id")
    private Cart cart;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private ProductEntity product;

    @Column(name = "sizes")
    @Enumerated(EnumType.STRING)
    private Size size;

    private Integer quantity;

    private String color;

    private Double price;

    private Double totalPrice;

}
