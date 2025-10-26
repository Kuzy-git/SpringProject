package ru.kuznetsova.SpringProject.task15;

import org.springframework.stereotype.Component;

@Component
public class ServiceConfiguration {
    private String name = "DefaultConfig";

    @Override
    public String toString() {
        return "ServiceConfiguration{name='" + name + "'}";
    }
}

