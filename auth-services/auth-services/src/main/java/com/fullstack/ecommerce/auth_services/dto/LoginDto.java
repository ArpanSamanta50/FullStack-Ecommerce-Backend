package com.fullstack.ecommerce.auth_services.dto;


import com.fullstack.ecommerce.auth_services.entity.Roles;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import javax.management.relation.Role;
import java.util.Set;

@Data
@Getter
@Setter
public class LoginDto {


    private String email;

    private String password;

    private Roles roles;

}
