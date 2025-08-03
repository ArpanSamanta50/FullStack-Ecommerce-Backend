package com.fullstack.ecommerce.product_services.Clients.ClientsConfig;

import com.fullstack.ecommerce.product_services.Context.UserContext;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


@Configuration
public class FeignClientInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        String token = getBearerTokenFromRequest();
        String mainToken=null;
        if(token!=null)
        {
             mainToken=token.split("Bearer ")[1];
        }

        if (mainToken != null) {
            template.header("Authorization", token);
        }


        Long userId= UserContext.getCurrentUserId();
        String myCurrentUserId= String.valueOf(userId);

        if(userId!=null)
        {
            template.header("X-User-Id", myCurrentUserId);
        }

    }

    private String getBearerTokenFromRequest() {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes == null) return null;

        HttpServletRequest request = attributes.getRequest();
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader;
        }

        return null;
    }
}