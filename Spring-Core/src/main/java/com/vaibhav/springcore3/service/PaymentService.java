package com.vaibhav.springcore3.service;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public PaymentService() {
        System.out.println("PaymentService Created");
    }
    public void processPayment(){
        System.out.println("Payment processed successfully");
    }
}
