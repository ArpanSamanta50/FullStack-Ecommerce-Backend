package com.fullstack.ecommerce.auth_services.annotation;

import com.fullstack.ecommerce.auth_services.exceptions.InvalidInputException;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmailValidation implements ConstraintValidator<EmailValidator, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value.contains("@") && value.contains(".") && value.length()>3)
            return true;
        else throw new InvalidInputException("Email is not in valid format ");
    }
}
