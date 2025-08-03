package com.fullstack.ecommerce.product_services.Context;


import org.springframework.stereotype.Component;

@Component
public class UserContext {

    public static final ThreadLocal<Long> currentUserId=new ThreadLocal<>();


    public static Long getCurrentUserId()
    {
        return currentUserId.get();
    }

    public static void setCurrentUserId(Long userId)
    {
        currentUserId.set(userId);
    }

    public static void clear()
    {
        currentUserId.remove();
    }
}
