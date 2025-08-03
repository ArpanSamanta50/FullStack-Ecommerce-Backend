package com.fullstack.ecommerce.product_services.clientDtos;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;


@Data
@Getter
@Setter
public class User implements UserDetails {



    private Long Id;

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private Set<Roles> roles;


    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<SimpleGrantedAuthority> simpleGrantedAuthorities=roles.stream()
                .map(role-> new SimpleGrantedAuthority("ROLE_"+role.name()))
                .collect(Collectors.toSet());
        return simpleGrantedAuthorities;
    }

    @Override
    public String getUsername() {
        return email;
    }


}
