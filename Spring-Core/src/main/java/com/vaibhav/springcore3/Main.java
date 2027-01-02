package com.vaibhav.springcore3;

import com.vaibhav.springcore3.config.AppConfig;
import com.vaibhav.springcore3.service.EmailService;
import com.vaibhav.springcore3.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();

        EmailService emailService = context.getBean(EmailService.class);
        EmailService emailService2 = context.getBean(EmailService.class);

        System.out.println(emailService == emailService2);

        context.close();
    }
}
/*
Your requirements:
1. Create AnnotationConfigApplicationContext.
2. Pass AppConfig.class.
3. Retrieve OrderService.
4. Call placeOrder().
5. Retrieve EmailService twice.
6. Compare both objects using ==.
7. Close the context.
 */