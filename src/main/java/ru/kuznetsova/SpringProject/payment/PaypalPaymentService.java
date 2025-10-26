package ru.kuznetsova.SpringProject.payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class PaypalPaymentService implements PaymentService {
    @Override
    public void processPayment() {
        System.out.println("Processing payment through PaypalPaymentService");
    }
}
