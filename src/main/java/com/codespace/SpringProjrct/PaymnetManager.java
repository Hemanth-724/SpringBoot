package com.codespace.SpringProjrct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Qualifier;

@Component
public class PaymnetManager {
    @Autowired
    @Qualifier("netbanking")
    private PaymentService paymentService;


    public void makePayment() {
        paymentService.processPayment();
    }
}
