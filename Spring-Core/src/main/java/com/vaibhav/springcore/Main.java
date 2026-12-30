package com.vaibhav.springcore;

import com.vaibhav.springcore.config.AppConfig;
import com.vaibhav.springcore.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();

        User user = context.getBean("myUser",  User.class);
        System.out.println("User Name: " + user.name + ", Age: " +  user.age);
    }
}
