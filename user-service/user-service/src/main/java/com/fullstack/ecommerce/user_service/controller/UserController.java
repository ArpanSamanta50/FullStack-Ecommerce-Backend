package com.fullstack.ecommerce.user_service.controller;


import com.fullstack.ecommerce.user_service.client.AuthClient;
import com.fullstack.ecommerce.user_service.client.dto.UserDto;
import com.fullstack.ecommerce.user_service.context.UserContext;
import com.fullstack.ecommerce.user_service.dto.AddressDto;
import com.fullstack.ecommerce.user_service.dto.CurrentUserDto;
import com.fullstack.ecommerce.user_service.entity.Address;
import com.fullstack.ecommerce.user_service.services.Services;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final AuthClient authClient;

    private final Services services;


    @GetMapping(path = "/getId")
    public ResponseEntity<Long> UserId(HttpServletRequest request)
    {
        System.out.println(request.getHeader("X-User-Id"));
        System.out.println(UserContext.getCurrentUserId());
        return ResponseEntity.ok(UserContext.getCurrentUserId());
    }


    @GetMapping(path = "/currentUser")
    public ResponseEntity<UserDto> currentUser() {

        return ResponseEntity.ok(services.getCurrentUser());
    }
    @GetMapping(path = "/currentUser/{id}")
    public ResponseEntity<CurrentUserDto> getMyUser(@PathVariable Long id) {

        return ResponseEntity.ok(services.getMyUser(id));
    }


    @GetMapping(path = "/getMessage")
    public ResponseEntity<String> getMessage()
    {
        return ResponseEntity.ok(authClient.demo());
    }


    @PostMapping(path = "/createAddress")
    public ResponseEntity<AddressDto> createAddress(@RequestBody AddressDto addressDto)
    {
        AddressDto my_addressDto=services.createAddress(addressDto);
        return ResponseEntity.ok(my_addressDto);
    }

    @GetMapping(path = "/getAllAddresses")
    public List<AddressDto> getAllAddress()
    {
        List<AddressDto> my_addressDto=services.getAllAddresses();
        return my_addressDto;
    }

    @GetMapping(path = "/isAddressExist/{addressId}")
    public boolean isAddressExist(@RequestParam("addressId") Long addressId)
    {
        return services.isAddressExist(addressId);
    }


    @PostMapping(path = "/setupMyUser")
    public ResponseEntity<CurrentUserDto> createUser(@RequestBody CurrentUserDto currentUserDto){
        CurrentUserDto currentUser=services.setupMyCurrentUser(currentUserDto);

        return ResponseEntity.ok(currentUser);
    }


    @PutMapping(path = "address/{addressId}/{userId}")
    public ResponseEntity<AddressDto> setUserToAddress(@PathVariable Long addressId,@PathVariable Long userId)
    {
        AddressDto addressDto=services.setUserToAddress(addressId, userId);

        return ResponseEntity.ok(addressDto);
    }


    @PatchMapping(path = "updateAddress/{id}")
    public ResponseEntity<AddressDto> updateAddress(@RequestBody AddressDto addressDto, @PathVariable Long id)
    {
        AddressDto addressDto1=services.updateMyAddress(addressDto, id);
        return ResponseEntity.ok(addressDto1);
    }

    @GetMapping(path = "/getDeliverableAddress")
    public ResponseEntity<AddressDto> getDeliverableAddress()
    {
        AddressDto addressDto=services.getDeliverableAddress();
        return ResponseEntity.ok(addressDto);
    }

    @PutMapping(path = "makeAddressDeliverable/{addressId}")
    public ResponseEntity<AddressDto> makeAddressDeliverable(@PathVariable Long addressId)
    {
        AddressDto addressDto=services.makeAddressDeliverable(addressId);
        return ResponseEntity.ok(addressDto);

    }

}
