package com.fullstack.ecommerce.auth_services.controller;



import com.fullstack.ecommerce.auth_services.dto.LoginDto;
import com.fullstack.ecommerce.auth_services.dto.RefreshTokenDto;
import com.fullstack.ecommerce.auth_services.dto.SignUpDto;
import com.fullstack.ecommerce.auth_services.dto.UserDto;
import com.fullstack.ecommerce.auth_services.entity.User;
import com.fullstack.ecommerce.auth_services.exceptions.ResourceNotFoundException;
import com.fullstack.ecommerce.auth_services.services.AuthServices;
import com.fullstack.ecommerce.auth_services.services.TokenServices;
import com.fullstack.ecommerce.auth_services.services.UserServices;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(path = "/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthServices authServices;
    private final UserServices userServices;
    private final TokenServices tokenServices;



    @GetMapping(path = "/test")
    public String demo()
    {
        return "Hello";
    }


    @GetMapping("/getUser")
    public UserDto getUser(@RequestParam("id") Long Id)
    {
        return userServices.getUserById(Id);
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody @Validated SignUpDto signUpDto,
                                          HttpServletRequest request, HttpServletResponse response) throws BadRequestException {
        UserDto user=authServices.signup(signUpDto);

        Cookie cookie=new Cookie("refreshToken", user.getRefreshToken());
        cookie.setHttpOnly(true);
        response.addCookie(cookie);

        return ResponseEntity.ok(user);
    }


    @PostMapping("/login")
    public ResponseEntity<UserDto> login(@RequestBody LoginDto loginDto,
                                         HttpServletRequest request, HttpServletResponse response)
    {
        UserDto userDto=authServices.login(loginDto);

        Cookie cookie=new Cookie("refreshToken", userDto.getRefreshToken());

        cookie.setMaxAge(60*60*50);
        cookie.setSecure(false);
        response.addCookie(cookie);

        return ResponseEntity.ok(userDto);
    }




    @GetMapping("/tokeExist")
    public boolean isTokenExist(@RequestParam("token") String token)
    {
        return tokenServices.isTokenExist(token);
    }



}
