package com.fullstack.ecommerce.product_services.repository;

import com.fullstack.ecommerce.product_services.entity.PaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentDetailsRepository extends JpaRepository<PaymentDetails, Long> {
}
