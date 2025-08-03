package com.fullstack.ecommerce.auth_services.exceptions;

public class InvalidInputException extends RuntimeException{

    public InvalidInputException(String message)
    {
        super(message);
    }
}
