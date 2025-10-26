package ru.kuznetsova.SpringProject.task15;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationServiceTask15 {

    @Autowired
    public void configure(ServiceConfiguration configuration) {
        System.out.println("Configured with: " + configuration);
    }
}

