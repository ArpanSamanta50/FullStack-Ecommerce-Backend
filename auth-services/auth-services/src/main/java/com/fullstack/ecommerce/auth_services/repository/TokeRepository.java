package com.fullstack.ecommerce.auth_services.repository;

import com.fullstack.ecommerce.auth_services.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokeRepository extends JpaRepository<Token, Long> {


    List<Token> findByUserid(Long user_id);

    boolean existsByToken(String token);
}
