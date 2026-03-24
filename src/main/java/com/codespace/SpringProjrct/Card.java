package com.codespace.SpringProjrct;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service("card")
public class Card implements PaymentService {

    @Value("${payment.message}")   
    private String message;

    public void processPayment() {
        System.out.println("Processing card payment...");
        System.out.println(message);
    }
}