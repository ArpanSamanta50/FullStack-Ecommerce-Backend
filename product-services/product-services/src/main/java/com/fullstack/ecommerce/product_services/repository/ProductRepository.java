package com.fullstack.ecommerce.product_services.repository;

import com.fullstack.ecommerce.product_services.entity.ProductEntity;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {


    @Query("SELECT DISTINCT p FROM ProductEntity p " +
            "WHERE (:firstLevelCategory IS NULL OR p.firstLevelCategory.name = :firstLevelCategory) " +
            "AND (:secondLevelCategory IS NULL OR p.secondLevelCategory.name = :secondLevelCategory) " +
            "AND (:thirdLevelCategory IS NULL OR p.thirdLevelCategory.name = :thirdLevelCategory) " +
            "AND (:minPrice IS NULL OR :maxPrice IS NULL OR p.price BETWEEN :minPrice AND :maxPrice) " +
            "AND (:minDiscount IS NULL OR p.discount_percentage >= :minDiscount) " +
            "AND (:maxDiscount IS NULL OR p.discount_percentage <= :maxDiscount)")
    Page<ProductEntity> filterProducts(
            @Param("firstLevelCategory") String firstLevelCategory,
            @Param("secondLevelCategory") String secondLevelCategory,
            @Param("thirdLevelCategory") String thirdLevelCategory,
            @Param("minPrice") Integer minPrice,
            @Param("maxPrice") Integer maxPrice,
            @Param("minDiscount") Integer minDiscount,
            @Param("maxDiscount") Integer maxDiscount,
            Pageable pageable);



    Optional<ProductEntity> findByTitle(String title);


    @Query("""
    SELECT p FROM ProductEntity p
    WHERE (:category IS NULL 
        OR p.firstLevelCategory.name = :category
        OR p.secondLevelCategory.name = :category
        OR p.thirdLevelCategory.name = :category)
    """)
    List<ProductEntity> findByAnyCategoryLevel(@Param("category") String category);


    @Query("SELECT p.firstLevelCategory.id FROM ProductEntity p WHERE p.id = :productId")
    Long findFirstLevelCategoryId(@Param("productId") Long productId);

    @Query("SELECT p.secondLevelCategory.id FROM ProductEntity p WHERE p.id = :productId")
    Long findSecondLevelCategoryId(@Param("productId") Long productId);

    @Query("SELECT p.thirdLevelCategory.id FROM ProductEntity p WHERE p.id = :productId")
    Long findThirdLevelCategoryId(@Param("productId") Long productId);

}
