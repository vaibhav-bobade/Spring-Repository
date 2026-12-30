package com.vaibhav.springcore.service2;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("upi")
//@Primary
public class UPIPayment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Payment done via UPI Payment.");
    }
}