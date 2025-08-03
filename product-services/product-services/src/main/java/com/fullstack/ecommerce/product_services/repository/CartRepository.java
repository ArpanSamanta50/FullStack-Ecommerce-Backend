package com.fullstack.ecommerce.product_services.repository;

import com.fullstack.ecommerce.product_services.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {


    Optional<List<Cart>> findByUserEmail(String email);
}
