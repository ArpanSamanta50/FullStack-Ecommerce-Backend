package com.fullstack.ecommerce.auth_services.exceptions;




public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message)
    {
        super(message);
    }
}
