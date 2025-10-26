package ru.kuznetsova.SpringProject.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import ru.kuznetsova.SpringProject.model.Product;

import java.util.List;

@Component
@Configuration
public class ConfigService {

    @Value("${spring.application.name}")
    private String appName;

    public void displayConfig() {
        System.out.println("App Name: " + appName);
    }

    @Bean
    public List<Product> products() {
        return List.of(
                new Product("Apple"),
                new Product("Banana"),
                new Product("Orange")
        );
    }
}

