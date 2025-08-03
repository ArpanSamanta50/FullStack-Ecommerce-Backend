package com.fullstack.ecommerce.product_services.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fullstack.ecommerce.product_services.enums.Size;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "product_entity")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;


    @Column(columnDefinition = "TEXT")
    private String product_desc;

    private int price;


    private int discount_price;

    private int discount_percentage;

    private int quantity;

    private String brand;

    private List<String> color;


    @Column(name = "sizes")
    @Enumerated(EnumType.STRING)
    private Set<Size> sizes;

    private String image_url;

    @ElementCollection
    @CollectionTable(name = "product_sub_images", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "sub_image")
    private List<String> subImages;

    @OneToMany(mappedBy = "product_entity", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<RatingAndReview> ratingAndReviews;


    @ManyToOne( fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "firstLevelCategory_id")
    private Category firstLevelCategory;

    @ManyToOne( fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "secondLevelCategory_id")
    private Category secondLevelCategory;

    @ManyToOne( fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "thirdLevelCategory_id")
    private Category thirdLevelCategory;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<CartItem> cartItems;

}
