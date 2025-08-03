package com.fullstack.ecommerce.product_services.exception;

public class UnAuthorizedException extends Exception{

    public UnAuthorizedException(String message)
    {
        super(message);
    }
}
