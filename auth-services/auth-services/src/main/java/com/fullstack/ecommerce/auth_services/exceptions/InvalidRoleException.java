package com.fullstack.ecommerce.auth_services.exceptions;

public class InvalidRoleException extends RuntimeException{

    public InvalidRoleException(String message)
    {
        super(message);
    }
}
