package com.fullstack.ecommerce.auth_services.advice;


import com.fullstack.ecommerce.auth_services.exceptions.InvalidInputException;
import com.fullstack.ecommerce.auth_services.exceptions.InvalidRoleException;
import com.fullstack.ecommerce.auth_services.exceptions.ResourceNotFoundException;
import com.fullstack.ecommerce.auth_services.exceptions.UnAuthorizedException;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.naming.AuthenticationException;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFoundException(
            ResourceNotFoundException resourceNotFoundException)
    {
        ApiError apiError=ApiError.builder()
                .message(resourceNotFoundException.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND)
                .build();


        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(UnAuthorizedException.class)
    public ResponseEntity<ApiError> handleUnAuthorization(UnAuthorizedException unAuthorizedException)
    {


        ApiError apiError=ApiError.builder()
                .message(unAuthorizedException.getMessage())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .build();


        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handleBadRequestException(
            BadRequestException badRequestException)
    {
        ApiError apiError=ApiError.builder()
                .message(badRequestException.getMessage())
                .httpStatus(HttpStatus.BAD_REQUEST)
                .build();


        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<ApiError> handleInputValidationException(
            InvalidInputException invalidInputException)
    {
        ApiError apiError=ApiError.builder()
                .message(invalidInputException.getMessage())
                .httpStatus(HttpStatus.NOT_ACCEPTABLE)
                .build();


        return new ResponseEntity<>(apiError, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiError> handleAuthenticationException(
            AuthenticationException authenticationException)
    {
        ApiError apiError=ApiError.builder()
                .message(authenticationException.getMessage())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .build();


        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler(InvalidRoleException.class)
    public ResponseEntity<ApiError> handleAuthenticationException(
            InvalidRoleException invalidRoleException)
    {
        ApiError apiError=ApiError.builder()
                .message(invalidRoleException.getMessage())
                .httpStatus(HttpStatus.NOT_ACCEPTABLE)
                .build();


        return new ResponseEntity<>(apiError, HttpStatus.NOT_ACCEPTABLE);
    }







}
