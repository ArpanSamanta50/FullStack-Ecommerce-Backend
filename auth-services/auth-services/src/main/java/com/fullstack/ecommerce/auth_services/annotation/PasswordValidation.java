package com.fullstack.ecommerce.auth_services.annotation;

import com.fullstack.ecommerce.auth_services.exceptions.InvalidInputException;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidation implements ConstraintValidator<PasswordValidator, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value.length() >= 4) return true;
        else throw new InvalidInputException("password length should be >=4 but it is "+value);
    }
}
