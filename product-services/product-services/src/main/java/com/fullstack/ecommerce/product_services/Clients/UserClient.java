package com.fullstack.ecommerce.product_services.Clients;


import com.fullstack.ecommerce.product_services.Clients.ClientsConfig.FeignClientInterceptor;
import com.fullstack.ecommerce.product_services.clientDtos.AddressDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "user-service", path = "/user", configuration = FeignClientInterceptor.class)
public interface UserClient {

    @GetMapping(path = "/getAllAddresses")
    public List<AddressDto> getAllAddress();

    @GetMapping(path = "/isAddressExist/{addressId}")
    public boolean isAddressExist(@RequestParam("addressId") Long addressId);

    @GetMapping(path = "/getDeliverableAddress")
    public AddressDto getDeliverableAddress();

}
