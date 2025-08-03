package com.fullstack.ecommerce.user_service.context;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Slf4j
@Component
public class UserInterceptor implements HandlerInterceptor {




        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
        {

            String userId=request.getHeader("X-User-Id");

            Long user_id=Long.valueOf(userId);
            UserContext.setCurrentUserId(user_id);
            return true;

        }

        @Override
        public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,Exception ex)
        {
            UserContext.remove();
        }


}
