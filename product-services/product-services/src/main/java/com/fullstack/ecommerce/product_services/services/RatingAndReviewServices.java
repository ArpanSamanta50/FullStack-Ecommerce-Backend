package com.fullstack.ecommerce.product_services.services;

import com.fullstack.ecommerce.product_services.dto.RatingAndReviewDto;
import com.fullstack.ecommerce.product_services.entity.RatingAndReview;

public interface RatingAndReviewServices {


    public RatingAndReviewDto giveRating(Double rating,Long productId);

    public RatingAndReviewDto giveReview(RatingAndReviewDto ratingAndReviewDto,Long productId);


    public RatingAndReviewDto editRating(Double rating, Long productId);

    public RatingAndReviewDto editReview(RatingAndReviewDto ratingAndReviewDto, Long productId);

    public Double getProductAverageRating(Long productId);

}
