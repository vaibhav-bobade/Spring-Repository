package com.vaibhav.springcore.service;

import com.vaibhav.springcore.service2.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private final PaymentService paymentService;

    @Autowired
    public OrderService( @Qualifier("upi") PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    public void placeOrder(){
        System.out.println("Order Placed!");
        paymentService.pay();
    }
}
