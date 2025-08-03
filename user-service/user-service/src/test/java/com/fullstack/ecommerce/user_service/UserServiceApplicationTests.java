package com.fullstack.ecommerce.user_service;

import com.fullstack.ecommerce.user_service.context.UserContext;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceApplicationTests {

	@Test
	void contextLoads() {

		System.out.println(UserContext.getCurrentUserId());
	}

}
