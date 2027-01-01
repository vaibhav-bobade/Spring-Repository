package com.vaibhav.springcore2;

import com.vaibhav.springcore2.BeanScopes.UserProfile;
import com.vaibhav.springcore2.BeanScopes.UserService;
import com.vaibhav.springcore2.config.AppConfig;
import com.vaibhav.springcore2.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();

        //Bean scopes
        //singleton
        UserService u1 = context.getBean(UserService.class);
        UserService u2 = context.getBean(UserService.class);
        System.out.println( u1 == u2);  //true

        //prototype
        UserProfile p1 = context.getBean(UserProfile.class);
        UserProfile p2 = context.getBean(UserProfile.class);
        System.out.println( p1 == p2);  //false
    }
}
