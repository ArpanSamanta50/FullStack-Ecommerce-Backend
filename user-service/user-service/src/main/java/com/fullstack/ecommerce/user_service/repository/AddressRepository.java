package com.fullstack.ecommerce.user_service.repository;

import com.fullstack.ecommerce.user_service.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {


    @Query("SELECT a FROM Address a WHERE (:user_id IS NULL OR a.user_id = :user_id) AND a.deliverable = true")
    Optional<Address> findDeliverableAddress(@Param("user_id") Long user_id);

    @Query("SELECT a FROM Address a WHERE (:user_id IS NULL OR a.user_id = :user_id)")
    List<Address> findAllByUserId(@Param("user_id") Long user_id);
}
