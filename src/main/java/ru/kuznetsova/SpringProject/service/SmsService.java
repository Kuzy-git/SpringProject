package ru.kuznetsova.SpringProject.service;

import org.springframework.stereotype.Component;

@Component
public class SmsService implements NotificationService {
    public void sendNotification(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

