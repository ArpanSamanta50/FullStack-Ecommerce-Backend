package com.fullstack.ecommerce.auth_services.advice;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Data
@Builder
@Getter
@Setter
public class ApiError {

    private HttpStatus httpStatus;


    private String message;
}
