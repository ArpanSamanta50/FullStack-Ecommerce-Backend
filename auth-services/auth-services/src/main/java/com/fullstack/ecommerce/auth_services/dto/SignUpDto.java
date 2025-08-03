package com.fullstack.ecommerce.auth_services.dto;


import com.fullstack.ecommerce.auth_services.annotation.EmailValidator;
import com.fullstack.ecommerce.auth_services.annotation.PasswordValidator;
import com.fullstack.ecommerce.auth_services.entity.Roles;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import java.util.Set;

@Data
@Getter
@Setter
public class SignUpDto {

    @NotNull
    @NotBlank
    @NotEmpty
    private String firstName;

    @NotNull
    @NotBlank
    @NotEmpty
    private String lastName;


    @EmailValidator
    private String email;

    @PasswordValidator
    private String password;

    private Set<Roles> roles;

}
