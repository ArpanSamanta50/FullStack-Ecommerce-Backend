package com.fullstack.ecommerce.user_service.repository;

import com.fullstack.ecommerce.user_service.entity.CurrentUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CurrentUserRepository extends JpaRepository<CurrentUser, Long> {

    Optional<CurrentUser> findByEmail(String email);

}
