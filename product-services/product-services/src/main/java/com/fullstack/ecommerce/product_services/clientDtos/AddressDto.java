package com.fullstack.ecommerce.product_services.clientDtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class AddressDto {
    private Long id;

    private String first_name;

    private String last_name;

    private Long pin;

    private String city;

    private String state;

}
