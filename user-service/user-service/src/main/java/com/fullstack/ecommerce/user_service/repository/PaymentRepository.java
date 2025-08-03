package com.fullstack.ecommerce.user_service.repository;

import com.fullstack.ecommerce.user_service.entity.PaymentInformation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<PaymentInformation, Long> {
}
