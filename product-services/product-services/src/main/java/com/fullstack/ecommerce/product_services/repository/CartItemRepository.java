package com.fullstack.ecommerce.product_services.repository;

import com.fullstack.ecommerce.product_services.dto.CartItemDto;
import com.fullstack.ecommerce.product_services.dto.ProductEntityDto;
import com.fullstack.ecommerce.product_services.entity.CartItem;
import com.fullstack.ecommerce.product_services.entity.ProductEntity;
import com.fullstack.ecommerce.product_services.enums.Size;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {


    @Transactional
    @Modifying
    @Query("DELETE FROM CartItem c WHERE c.userId = :userId AND c.Id = :cartItemId")
    void deleteByUserIdAndCartItemId(@Param("userId") Long userId, @Param("cartItemId") Long cartItemId);

    @Query("Select c from CartItem c where c.userId=:userId and c.Id=:Id")
    Optional<CartItem> findByUserIdAndId(@Param("userId") Long userId, @Param("Id") Long Id);


    @Query("Select c from CartItem c where c.userId =:userId and c.product.id =:productId and c.size=:size")
    Optional<CartItem> findByProductIdAndUserIdAndSize(@Param("productId") Long productId,
                                                        @Param("userId") Long userId,
                                                       @Param("size") Size size
    );
}
