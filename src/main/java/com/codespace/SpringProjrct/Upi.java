package com.codespace.SpringProjrct;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary  
public class Upi implements PaymentService {

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment...");
    }
}