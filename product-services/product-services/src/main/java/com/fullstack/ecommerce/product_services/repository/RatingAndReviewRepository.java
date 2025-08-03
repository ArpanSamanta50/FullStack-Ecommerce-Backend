package com.fullstack.ecommerce.product_services.repository;

import com.fullstack.ecommerce.product_services.entity.RatingAndReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface RatingAndReviewRepository extends JpaRepository<RatingAndReview, Long> {

   RatingAndReview findByEmail(String email);

   @Query("SELECT AVG(r.rating) FROM RatingAndReview r WHERE r.product_entity.id = :productId")
   Double findAverageRatingByProductId(@Param("productId") Long productId);

}
