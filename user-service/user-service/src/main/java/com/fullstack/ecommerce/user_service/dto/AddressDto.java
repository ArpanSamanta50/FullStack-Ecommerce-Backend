package com.fullstack.ecommerce.user_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fullstack.ecommerce.user_service.client.dto.UserDto;
import lombok.Data;


@Data
public class AddressDto {

    private Long id;

    private String first_name;

    private String last_name;

    private Long pin;

    private String city;

    private String state;

    private Long user_id;

    private boolean deliverable;

    private Long phone_no;
    private String address;


}
