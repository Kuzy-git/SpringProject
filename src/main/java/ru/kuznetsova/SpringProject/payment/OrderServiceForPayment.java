package ru.kuznetsova.SpringProject.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderServiceForPayment {
    private final PaymentService paymentService;

    @Autowired
    public OrderServiceForPayment(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void checkout() {
        paymentService.processPayment();
    }
}
