package com.fullstack.ecommerce.auth_services.services;

import com.fullstack.ecommerce.auth_services.dto.UserDto;
import com.fullstack.ecommerce.auth_services.entity.User;
import com.fullstack.ecommerce.auth_services.exceptions.ResourceNotFoundException;
import com.fullstack.ecommerce.auth_services.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class UserServices implements UserDetailsService {


    private final UserRepository userRepository;
    private final ModelMapper modelMapper;






    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user=userRepository.findByEmail(username).orElse(null);

        if(user==null)
        {
            throw new BadCredentialsException("user not found by email "+ username);
        }

        return user;
    }


    public UserDto getUserById(Long Id)
    {

        if(Id!=null)
        {
            User user= userRepository.findById(Id).orElseThrow(()->new ResourceNotFoundException("user not found by id: "+Id));
            return modelMapper.map(user, UserDto.class);
        }

        return null;
    }

    public User getUserByUserId(Long id)
    {
        return userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("user not found by id"));
    }
}
