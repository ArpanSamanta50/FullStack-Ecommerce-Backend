package com.fullstack.ecommerce.auth_services.services;


import com.fullstack.ecommerce.auth_services.dto.LoginDto;
import com.fullstack.ecommerce.auth_services.dto.SignUpDto;
import com.fullstack.ecommerce.auth_services.dto.UserDto;
import com.fullstack.ecommerce.auth_services.entity.Roles;
import com.fullstack.ecommerce.auth_services.entity.User;
import com.fullstack.ecommerce.auth_services.exceptions.InvalidInputException;
import com.fullstack.ecommerce.auth_services.exceptions.InvalidRoleException;
import com.fullstack.ecommerce.auth_services.exceptions.ResourceNotFoundException;
import com.fullstack.ecommerce.auth_services.exceptions.UnAuthorizedException;
import com.fullstack.ecommerce.auth_services.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.util.*;


@Service
@RequiredArgsConstructor
public class AuthServices {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JWTServices jwtServices;
    private final AuthenticationManager authenticationManager;
    private final TokenServices tokenServices;






    public UserDto signup(SignUpDto signUpDto) throws BadRequestException {

        User user=userRepository.findByEmail(signUpDto.getEmail()).orElse(null);


        if(user!=null)
        {
            throw new BadRequestException("user already exist, proceed to login "+user.getUsername());
        }



        User myUser=modelMapper.map(signUpDto, User.class);

        myUser.setPassword(passwordEncoder.encode(signUpDto.getPassword()));


        if(signUpDto.getRoles()==null || signUpDto.getRoles().isEmpty())
        {
            Set<Roles> roles=new HashSet<>();
            roles.add(Roles.USER);
            myUser.setRoles(roles);
        }


        User savedUser=userRepository.save(myUser);

        UserDto userDto= modelMapper.map(savedUser, UserDto.class);

        tokenServices.deleteTokens(userDto.getId());
        String token= jwtServices.generateAccessToken(savedUser);
        String refreshToken=jwtServices.generateRefreshToken(savedUser);
        userDto.setToken(token);
        userDto.setRefreshToken(refreshToken);

        tokenServices.saveToken(token, userDto.getId());


        return userDto;
    }



    public UserDto login(LoginDto loginDto)
    {


            User user = userRepository.findByEmail(loginDto.getEmail()).orElse(null);

            if (user == null) {
                throw new ResourceNotFoundException("user not exist please signup first " + loginDto.getEmail());

            }


             if ( !user.getRoles().contains(loginDto.getRoles())) {
                 throw new InvalidRoleException("Invalid role for this user. Expected role: " + user.getRoles());
             }


            try {
                Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));


                User authenticatedUser = (User) authentication.getPrincipal();

                UserDto userDto = modelMapper.map(authenticatedUser, UserDto.class);

                tokenServices.deleteTokens(userDto.getId());
                String token = jwtServices.generateAccessToken(authenticatedUser);
                String refreshToken= jwtServices.generateRefreshToken(authenticatedUser);


                userDto.setToken(token);
                userDto.setRefreshToken(refreshToken);

                tokenServices.saveToken(token, userDto.getId());

                return userDto;

            }catch (Exception e)
            {
                System.out.println(e.getMessage());
                throw new UnAuthorizedException(e.getMessage());
            }
    }

    public boolean logout(Long userId)
    {


        if(userId==null)
        {
            throw new ResourceNotFoundException("user not exist by id "+userId);
        }
        tokenServices.deleteTokens(userId);
        return true;
    }


    public UserDto refresh(String refreshToken)
    {
        Long userId= jwtServices.getUserIdFromToken(refreshToken);

        User user=null;
        if(userId!=null)
        {
             user=userRepository.findById(userId).orElse(null);
             tokenServices.deleteTokens(userId);
        }

        if(user!= null)
        {

            String token= jwtServices.generateAccessToken(user);

            tokenServices.saveToken(token, userId);

            UserDto userDto=modelMapper.map(user, UserDto.class);
            userDto.setToken(token);
            return userDto;
        }

        return null;
    }
}
