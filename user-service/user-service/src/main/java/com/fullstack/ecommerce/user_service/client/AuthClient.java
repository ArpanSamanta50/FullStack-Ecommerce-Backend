package com.fullstack.ecommerce.user_service.client;

import com.fullstack.ecommerce.user_service.client.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "auth-services", path = "/auth")
public interface AuthClient {



    @GetMapping("/getUser")
    UserDto getUser(@RequestParam("id") Long Id);

    @GetMapping(path = "/test")
    public String demo();

    @GetMapping("/tokeExist")
    boolean isTokenExist(@RequestParam("token") String token);


}
