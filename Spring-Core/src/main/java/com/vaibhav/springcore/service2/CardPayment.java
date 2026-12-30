package com.vaibhav.springcore.service2;

import org.springframework.stereotype.Component;

@Component("card")
public class CardPayment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Payment done Via Card Payment.");
    }
}
