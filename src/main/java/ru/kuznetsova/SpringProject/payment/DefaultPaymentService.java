package ru.kuznetsova.SpringProject.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DefaultPaymentService implements PaymentService {
    public void processPayment() {
        System.out.println("Processing payment through DefaultPaymentService");
    }
}




