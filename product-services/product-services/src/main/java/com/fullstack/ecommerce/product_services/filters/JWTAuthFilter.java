package com.fullstack.ecommerce.product_services.filters;



import com.fullstack.ecommerce.product_services.Clients.AuthClient;
import com.fullstack.ecommerce.product_services.clientDtos.User;
import com.fullstack.ecommerce.product_services.clientDtos.UserDto;
import com.fullstack.ecommerce.product_services.exception.ResourceNotFoundException;
import com.fullstack.ecommerce.product_services.services.JWTServices;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.UnavailableException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.http.HttpStatus;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
@RequiredArgsConstructor
public class JWTAuthFilter extends OncePerRequestFilter {

    private final AuthClient authClient;

    private final JWTServices jwtServices;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


        String header=request.getHeader("Authorization");
        boolean isGetAllProducts=request.getRequestURI().contains("getAllProducts");

        boolean isGetProduct=request.getRequestURI().contains("getProduct");

        if(isGetProduct || isGetAllProducts)
        {
            filterChain.doFilter(request, response);
            return;
        }

        if ( header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);

            if (!authClient.isTokenExist(token)) {
                response.setContentType("application/json");
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Token does not exist");
                response.getWriter().flush();

                return; // Stop further processing
            }
            Long userId=jwtServices.getUserIdFromToken(token);
            UserDto user=authClient.getUser(userId);

            if(user!=null)
            {

                Set<SimpleGrantedAuthority> authorities = user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                        .collect(Collectors.toSet());
                UsernamePasswordAuthenticationToken authentication=
                        new UsernamePasswordAuthenticationToken(user, null, authorities);

                SecurityContextHolder.getContext().setAuthentication(authentication);

            }

            filterChain.doFilter(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Missing or invalid Authorization header");
            response.getWriter().flush();
            return;
        }


    }
}
