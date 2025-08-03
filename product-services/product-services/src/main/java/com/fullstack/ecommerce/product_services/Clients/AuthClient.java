package com.fullstack.ecommerce.product_services.Clients;

import com.fullstack.ecommerce.product_services.clientDtos.User;
import com.fullstack.ecommerce.product_services.clientDtos.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "auth-services", path = "/auth")
public interface AuthClient {

    @GetMapping("/getUser")
    UserDto getUser(@RequestParam("id") Long Id);


    @GetMapping("/tokeExist")
    boolean isTokenExist(@RequestParam("token") String token);
}
