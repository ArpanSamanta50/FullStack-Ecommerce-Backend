package com.fullstack.ecommerce.user_service.services;


import com.fullstack.ecommerce.user_service.client.AuthClient;
import com.fullstack.ecommerce.user_service.client.dto.UserDto;
import com.fullstack.ecommerce.user_service.context.UserContext;
import com.fullstack.ecommerce.user_service.dto.AddressDto;
import com.fullstack.ecommerce.user_service.dto.CurrentUserDto;
import com.fullstack.ecommerce.user_service.entity.Address;
import com.fullstack.ecommerce.user_service.entity.CurrentUser;
import com.fullstack.ecommerce.user_service.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.user_service.repository.AddressRepository;
import com.fullstack.ecommerce.user_service.repository.CurrentUserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class Services implements UserDetailsService {

    private final CurrentUserRepository userRepository;
    private final AddressRepository addressRepository;

    private final AuthClient authClient;

    private final ModelMapper modelMapper;


    public UserDto getCurrentUser() {
        Long userId = UserContext.getCurrentUserId();

        if (userId == null) {
            throw new RuntimeException("UserId is missing in UserContext");
        }

        return authClient.getUser(userId);
    }

    public AddressDto createAddress(AddressDto addressDto) {
        Long userId = UserContext.getCurrentUserId();


        Address address = modelMapper.map(addressDto, Address.class);
        List<Address> previousAddresses=addressRepository.findAllByUserId(userId);


        if(previousAddresses!=null && previousAddresses.size()>=4)
        {
            for(int i=0; i<=previousAddresses.size()-4 ; i++)
            {
                addressRepository.delete(previousAddresses.get(i));
            }
        }

        address.setUser_id(userId);
        address.setDeliverable(false);
        Address newSavedAddress = addressRepository.save(address);
        return modelMapper.map(newSavedAddress, AddressDto.class);

    }

    public AddressDto setUserToAddress(Long addressId, Long userId) {
        Address address = addressRepository.findById(addressId).orElse(null);
        CurrentUser currentUser = userRepository.findById(userId).orElse(null);

        if (currentUser != null && address != null) {
            // Set both sides
            address.setUser(currentUser);
            currentUser.getMy_address().add(address);

            addressRepository.save(address); // Save the owning side
        }

        return modelMapper.map(address, AddressDto.class);
    }


    public CurrentUserDto getMyUser(Long id) {
        CurrentUser currentUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Not found By Id"));


        return modelMapper.map(currentUser, CurrentUserDto.class);
    }


    public CurrentUserDto setupMyCurrentUser(CurrentUserDto currentUserDto) {
        UserDto userDto = getCurrentUser();
        Optional<CurrentUser> currentUser = userRepository.findByEmail(userDto.getEmail());

        if (currentUser.isEmpty()) {
            CurrentUser currentUser1 = modelMapper.map(currentUserDto, CurrentUser.class);
            CurrentUser savedUser = userRepository.save(currentUser1);
            return modelMapper.map(savedUser, CurrentUserDto.class);

        } else {
            throw new RuntimeException("User already exist ");
        }


    }


    public AddressDto updateMyAddress(AddressDto addressDto, Long id) {
        Address address = addressRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("address not found by id " + id));

        CurrentUser user = address.getUser();

        modelMapper.map(addressDto, address);

        address.setId(id);

        if (user != null) {
            address.setUser(user);
        }

        Address savedAddress = addressRepository.save(address);


        return modelMapper.map(savedAddress, AddressDto.class);

    }


    public List<AddressDto> getAllAddresses() {
        Long userId=UserContext.getCurrentUserId();
        List<Address> addresses = addressRepository.findAllByUserId(userId);

        if(addresses!=null && !addresses.isEmpty())
        {
            List<AddressDto> addressDto = addresses.stream().map(address -> modelMapper.map(address, AddressDto.class))
                    .collect(Collectors.toList());


            return addressDto;
        }
        else{
            throw new ResourceNotFoundException("No address found for this user: "+userId);
        }



    }

    public AddressDto getDeliverableAddress() {
        Long userId=UserContext.getCurrentUserId();
        Address address = addressRepository.findDeliverableAddress(userId)
                .orElseThrow(() -> new ResourceNotFoundException("deliverable address not found"));

        return modelMapper.map(address, AddressDto.class);
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }

    public boolean isAddressExist(Long addressId) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not exist by id " + addressId));


        return true;

    }


    public AddressDto makeAddressDeliverable(Long addressId) {
        Address address = addressRepository.findById(addressId).orElseThrow(() ->
                new ResourceNotFoundException("address not found"));

        address.setDeliverable(true);

        Long userId=UserContext.getCurrentUserId();
        List<Address> addresses=addressRepository.findAllByUserId(userId);

        for (int i = 0; i < addresses.size(); i++) {
            if(!addresses.get(i).getId().equals(addressId))
            {
                addresses.get(i).setDeliverable(false);
                addressRepository.save(addresses.get(i));
            }
        }

        Address savedAddress = addressRepository.save(address);

        return modelMapper.map(savedAddress, AddressDto.class);
    }


}



