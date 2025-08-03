package com.fullstack.ecommerce.product_services.Context;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;


@Component
@Slf4j
public class UserInterceptor implements HandlerInterceptor {

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        boolean isGetAllProducts=request.getRequestURI().contains("getAllProducts");

        boolean isGetProduct=request.getRequestURI().contains("getProduct");

        if(isGetAllProducts || isGetProduct) {

            return true;
        }

        String userId = request.getHeader("X-User-Id");
        UserContext.setCurrentUserId(Long.valueOf(userId));
        return true;


    }

    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {

        UserContext.clear();
    }
}
