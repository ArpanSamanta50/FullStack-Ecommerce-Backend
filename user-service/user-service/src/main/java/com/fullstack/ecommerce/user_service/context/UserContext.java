package com.fullstack.ecommerce.user_service.context;


import org.springframework.stereotype.Component;

@Component
public class UserContext {

    public static final ThreadLocal<Long> currentUserId=new ThreadLocal<>();


    public static void setCurrentUserId(Long userId)
    {
        currentUserId.set(userId);
    }



    public static Long getCurrentUserId()
    {
        return currentUserId.get();
    }

    public static void remove()
    {
        currentUserId.remove();
    }
}
