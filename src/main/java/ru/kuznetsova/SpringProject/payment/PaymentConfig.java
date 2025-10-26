package ru.kuznetsova.SpringProject.payment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean
    public PaymentService paymentService() {
        return new CreditCardPaymentService();
    }
}

