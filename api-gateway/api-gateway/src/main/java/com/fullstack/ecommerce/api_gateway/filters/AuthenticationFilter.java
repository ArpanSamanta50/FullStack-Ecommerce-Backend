package com.fullstack.ecommerce.api_gateway.filters;

import com.fullstack.ecommerce.api_gateway.exception.UnauthorizedException;
import com.fullstack.ecommerce.api_gateway.services.JwtServices;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config>{


    private final JwtServices jwtServices;


    public AuthenticationFilter(JwtServices jwtServices) {
        super(Config.class);
        this.jwtServices = jwtServices;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return new GatewayFilter() {
            @Override
            public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {


                String headers=exchange.getRequest().getHeaders().getFirst("Authorization");

                boolean getAllProducts=String.valueOf(exchange.getRequest().getURI()).contains("getAllProducts");
                boolean getProduct=String.valueOf(exchange.getRequest().getURI()).contains("getProduct");


                if(getAllProducts || getProduct)
                {
                    return chain.filter(exchange);
                }

                if(headers!=null && headers.startsWith("Bearer "))
                {
                    String token=headers.split("Bearer ")[1];


                    String userId=jwtServices.getUserIdFromToken(token);

                    if(!jwtServices.isTokenValid(token))
                    {
                        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                        return exchange.getResponse().setComplete();
                    }


                        ServerWebExchange modifiedExchange = exchange.mutate()
                                .request(r -> r.header("X-User-Id", userId)).build();

                        return chain.filter(modifiedExchange);
                }
                else{
                   exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                   return exchange.getResponse().setComplete();

                }

            }
        };
    }

    static class Config{

    }
}
