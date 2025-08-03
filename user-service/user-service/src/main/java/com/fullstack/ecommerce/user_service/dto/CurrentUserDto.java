package com.fullstack.ecommerce.user_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Data
@Getter
@Setter
public class CurrentUserDto {


    private Long Id;

    private String first_name;

    private String last_name;

    private List<AddressDto> my_address;

    private String email;

}
