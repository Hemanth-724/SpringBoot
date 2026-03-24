package com.codespace.SpringProjrct;
import org.springframework.stereotype.Service;

@Service("netbanking")
public class Netbanking implements PaymentService {
    @Override
    public void processPayment() {
        System.out.println("Processing netbanking payment...");
    }
    
}
