package com.vaibhav.springcore3.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class EmailService {
    public EmailService(){
        System.out.println("EmailService Created");
    }
    public void sendEmail(){
        System.out.println("Order Confirmation Email Sent");
    }
}
/*
Create EmailService.java.

Requirements:
- Create a constructor that prints "EmailService Created".
- Create a method sendEmail() that prints "Order Confirmation Email Sent".
 */