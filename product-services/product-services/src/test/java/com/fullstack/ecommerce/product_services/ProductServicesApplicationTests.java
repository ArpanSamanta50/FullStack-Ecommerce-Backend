package com.fullstack.ecommerce.product_services;

import com.fullstack.ecommerce.product_services.Context.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class ProductServicesApplicationTests {

	@Test
	void contextLoads() {
		Long userId=UserContext.getCurrentUserId();
		log.info(String.valueOf(userId));
		System.out.println(userId);
	}

}
