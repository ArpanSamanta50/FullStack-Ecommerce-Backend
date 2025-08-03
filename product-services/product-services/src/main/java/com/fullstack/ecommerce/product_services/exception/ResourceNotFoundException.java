package com.fullstack.ecommerce.product_services.exception;



public class ResourceNotFoundException extends RuntimeException{


    public ResourceNotFoundException(String message){
        super(message);
    }
}
