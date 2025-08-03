package com.fullstack.ecommerce.auth_services.config;


import com.fullstack.ecommerce.auth_services.dto.UserDto;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;

@Configuration
public class AppConfig {


    @Bean
    public ModelMapper modelMapper()
    {
        return new ModelMapper();
    }





}
