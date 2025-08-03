package com.fullstack.ecommerce.auth_services.filters;



import com.fullstack.ecommerce.auth_services.annotation.PasswordValidator;
import com.fullstack.ecommerce.auth_services.dto.UserDto;
import com.fullstack.ecommerce.auth_services.entity.User;

import com.fullstack.ecommerce.auth_services.exceptions.ResourceNotFoundException;
import com.fullstack.ecommerce.auth_services.services.JWTServices;
import com.fullstack.ecommerce.auth_services.services.TokenServices;

import com.fullstack.ecommerce.auth_services.services.UserServices;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.UnavailableException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.ui.ModelMap;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Configuration
@RequiredArgsConstructor
public class JWTAuthFilter extends OncePerRequestFilter {

    private final TokenServices tokenServices;
    private final JWTServices jwtServices;
    private final UserServices userServices;
    private final ModelMapper modelMapper;


    @Autowired
    private HandlerExceptionResolver handlerExceptionResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


        String header=request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
                    String token=header.split("Bearer ")[1];

                    if(!tokenServices.isTokenExist(token))
                    {
                        throw new ResourceNotFoundException("token not exist");
                    }
                    Long userId = jwtServices.getUserIdFromToken(token);



                    if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                        User user=userServices.getUserByUserId(userId);


                        if (user != null) {
                            UsernamePasswordAuthenticationToken authentication =
                                    new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

                            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                            SecurityContextHolder.getContext().setAuthentication(authentication);
                        }
                    }

                    filterChain.doFilter(request, response);
        }catch (Exception e)
        {
            handlerExceptionResolver.resolveException(request, response,null,e);
        }
    }
}
