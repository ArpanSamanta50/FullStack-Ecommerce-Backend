package com.fullstack.ecommerce.product_services.exception;

public class BadRequestException extends RuntimeException{

    public BadRequestException(String message)
    {
        super(message);
    }
}
