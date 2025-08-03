package com.fullstack.ecommerce.product_services.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Getter
@Setter
@Table(name = "rating_review_entity")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingAndReview {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long user_id;

    private String email;

    private Double rating;

    @Column(columnDefinition = "TEXT")
    private String review;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductEntity product_entity;
}
