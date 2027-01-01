package com.vaibhav.springcore2.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    PaymentService paymentService;

    //here @Lazy acts as a proxy object, and actual object is created when
    //proxy object method is called
    public OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order Placed");
    }
}
