package com.fullstack.ecommerce.auth_services.exceptions;

public class UnAuthorizedException extends RuntimeException{

    public UnAuthorizedException(String message)
    {
        super(message);
    }
}
