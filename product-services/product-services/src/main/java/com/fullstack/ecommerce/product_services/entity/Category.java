package com.fullstack.ecommerce.product_services.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "category_entity")
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_category_name")
    private Category parent_category;

    private int level;

    @OneToMany(mappedBy = "firstLevelCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductEntity> firstLevelProducts;

    @OneToMany(mappedBy = "secondLevelCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductEntity> secondLevelProducts;

    @OneToMany(mappedBy = "thirdLevelCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductEntity> thirdLevelProducts;


}
