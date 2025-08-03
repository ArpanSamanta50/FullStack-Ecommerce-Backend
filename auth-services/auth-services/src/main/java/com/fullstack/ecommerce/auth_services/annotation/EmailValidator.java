package com.fullstack.ecommerce.auth_services.annotation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Constraint(validatedBy = {EmailValidation.class})
public @interface EmailValidator {

    String message() default "password length should be greater than 4";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
