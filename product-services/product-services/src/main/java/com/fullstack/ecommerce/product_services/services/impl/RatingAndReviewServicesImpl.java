package com.fullstack.ecommerce.product_services.services.impl;


import com.fullstack.ecommerce.product_services.Clients.AuthClient;
import com.fullstack.ecommerce.product_services.Context.UserContext;
import com.fullstack.ecommerce.product_services.clientDtos.User;
import com.fullstack.ecommerce.product_services.clientDtos.UserDto;
import com.fullstack.ecommerce.product_services.dto.RatingAndReviewDto;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import com.fullstack.ecommerce.product_services.entity.RatingAndReview;
import com.fullstack.ecommerce.product_services.exception.BadRequestException;
import com.fullstack.ecommerce.product_services.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.product_services.repository.ProductRepository;
import com.fullstack.ecommerce.product_services.repository.RatingAndReviewRepository;
import com.fullstack.ecommerce.product_services.services.RatingAndReviewServices;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RatingAndReviewServicesImpl implements RatingAndReviewServices {

    private final RatingAndReviewRepository ratingAndReviewRepository;
    private final ProductRepository productRepository;
    private final AuthClient authClient;
    private final ModelMapper modelMapper;

    @Override
    public RatingAndReviewDto giveRating(Double rating, Long productId) {

        Long userId= UserContext.getCurrentUserId();
        UserDto currentUser=authClient.getUser(userId);

        RatingAndReview ratingAndReview=ratingAndReviewRepository.findByEmail(currentUser.getEmail());

        ProductEntity product=productRepository.findById(productId)
                .orElseThrow(()->
                    new ResourceNotFoundException("Product not found By id "+ productId)
                );

        if(ratingAndReview!=null)
        {
            if(ratingAndReview.getRating()==null )
            {
                ratingAndReview.setRating(rating);
            }
            else{
                editRating(rating, productId);
            }
        }



        if(ratingAndReview==null){
            ratingAndReview=RatingAndReview.builder()
                    .rating(rating)
                    .product_entity(product)
                    .email(currentUser.getEmail())
                    .build();
        }


        RatingAndReview savedRatingAndReview= ratingAndReviewRepository.save(ratingAndReview);

//        product.getRatingAndReviews().add(ratingAndReview);
//        productRepository.save(product);


        return modelMapper.map(savedRatingAndReview, RatingAndReviewDto.class);
    }

    @Override
    public RatingAndReviewDto giveReview(RatingAndReviewDto ratingAndReviewDto, Long productId) {

        Long userId= UserContext.getCurrentUserId();
        UserDto currentUser=authClient.getUser(userId);

        RatingAndReview ratingAndReview=ratingAndReviewRepository.findByEmail(currentUser.getEmail());




        ProductEntity product=productRepository.findById(productId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Product not found By id "+ productId)
                );

        if(ratingAndReview!=null)
        {
            if(ratingAndReview.getReview()==null )
            {
                ratingAndReview.setReview(ratingAndReviewDto.getReview());
            }
            else{
               editReview(ratingAndReviewDto, productId);
            }
        }



        if(ratingAndReview==null){
            ratingAndReview=RatingAndReview.builder()
                    .review(ratingAndReviewDto.getReview())
                    .product_entity(product)
                    .email(currentUser.getEmail())
                    .build();
        }


        RatingAndReview savedRatingAndReview= ratingAndReviewRepository.save(ratingAndReview);

//        product.getRatingAndReviews().add(ratingAndReview);
//        productRepository.save(product);


        return modelMapper.map(ratingAndReview, RatingAndReviewDto.class);
    }

    @Override
    public RatingAndReviewDto editRating(Double rating, Long productId) {
        Long userId= UserContext.getCurrentUserId();
        UserDto currentUser=authClient.getUser(userId);

        RatingAndReview ratingAndReview=ratingAndReviewRepository.findByEmail(currentUser.getEmail());

        ProductEntity product=productRepository.findById(productId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Product not found By id "+ productId)
                );


        if(ratingAndReview==null)
        {
            throw new BadRequestException("rating and Review not exist");
        }

        ratingAndReview.setRating(rating);

        RatingAndReview ratingAndReviewSaved=ratingAndReviewRepository.save(ratingAndReview);

//        product.getRatingAndReviews().add(ratingAndReviewSaved);
//        productRepository.save(product);


        return modelMapper.map(ratingAndReviewSaved, RatingAndReviewDto.class);
    }

    @Override
    public RatingAndReviewDto editReview(RatingAndReviewDto ratingAndReviewDto, Long productId) {
        Long userId= UserContext.getCurrentUserId();
        UserDto currentUser = authClient.getUser(userId);

        RatingAndReview ratingAndReview=ratingAndReviewRepository.findByEmail(currentUser.getEmail());

        ProductEntity product=productRepository.findById(productId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Product not found By id "+ productId)
                );


        if(ratingAndReview==null)
        {
            throw new BadRequestException("rating and Review not exist");
        }

        ratingAndReview.setReview(ratingAndReviewDto.getReview());

        RatingAndReview ratingAndReviewSaved=ratingAndReviewRepository.save(ratingAndReview);

//        product.getRatingAndReviews().add(ratingAndReviewSaved);
//        productRepository.save(product);


        return modelMapper.map(ratingAndReviewSaved, RatingAndReviewDto.class);
    }

    @Override
    public Double getProductAverageRating(Long productId) {

        ProductEntity product=productRepository.findById(productId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Product not found By id "+ productId)
                );


        Double avgRating=ratingAndReviewRepository.findAverageRatingByProductId(productId);



        return avgRating;
    }
}
