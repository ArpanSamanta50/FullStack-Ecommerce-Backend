package com.fullstack.ecommerce.auth_services.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RefreshTokenDto {

    String refreshToken;
}
