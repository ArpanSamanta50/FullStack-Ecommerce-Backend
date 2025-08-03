package com.fullstack.ecommerce.product_services.repository;

import com.fullstack.ecommerce.product_services.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {



    List<OrderEntity> findByUserId(Long userId);
}
