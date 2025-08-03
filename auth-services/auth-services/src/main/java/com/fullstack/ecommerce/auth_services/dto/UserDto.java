package com.fullstack.ecommerce.auth_services.dto;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Getter
@Setter
public class UserDto {


    private Long Id;

    private String firstName;

    private String lastName;

    private String email;

    private String token;

    private Set<String> roles;

    public String refreshToken;
}
