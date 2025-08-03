package com.fullstack.ecommerce.user_service.client.dto;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class UserDto {

    private Long Id;

    private String firstName;

    private String lastName;

    private String email;

    private String token;
}
