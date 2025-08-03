package com.fullstack.ecommerce.user_service.advice;


import com.fullstack.ecommerce.user_service.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.user_service.exception.UnAuthorizedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {



    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFoundException(
        ResourceNotFoundException resourceNotFoundException
    )
    {
        ApiError apiError=ApiError.builder()
                .message(resourceNotFoundException.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND)
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }



    @ExceptionHandler(UnAuthorizedException.class)
    public ResponseEntity<ApiError> handleUnAuthorizedException(
            UnAuthorizedException unAuthorizedException
    )
    {
        ApiError apiError=ApiError.builder()
                .message(unAuthorizedException.getMessage())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }
}
