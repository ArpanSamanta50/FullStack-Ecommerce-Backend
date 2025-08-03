package com.fullstack.ecommerce.user_service.advice;


import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Data
@Getter
@Setter
@Builder
public class ApiError {

    private String message;

    private HttpStatus httpStatus;
}
