package com.fullstack.ecommerce.auth_services.controller;


import com.fullstack.ecommerce.auth_services.dto.RefreshTokenDto;
import com.fullstack.ecommerce.auth_services.dto.UserDto;
import com.fullstack.ecommerce.auth_services.exceptions.ResourceNotFoundException;
import com.fullstack.ecommerce.auth_services.services.AuthServices;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
@RequestMapping(path = "/authUser")
@RequiredArgsConstructor
public class AuthTwoController {


    private final AuthServices authServices;


    @PostMapping("/logout/{userId}")
    public boolean login(@PathVariable Long userId)
    {
        return authServices.logout(userId);

    }

    @PostMapping("/refresh")
    public ResponseEntity<UserDto> refresh(@RequestBody RefreshTokenDto refreshTokenDto)
    {

        UserDto userDto=authServices.refresh(refreshTokenDto.getRefreshToken());

        return ResponseEntity.ok(userDto);
    }


}
