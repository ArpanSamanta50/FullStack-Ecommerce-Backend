package com.fullstack.ecommerce.product_services.advice;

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

    private String message;

    private HttpStatus status;
}
