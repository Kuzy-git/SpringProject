package ru.kuznetsova.SpringProject.service;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.example.service")
public class ServiceAppConfig {
    // Spring will automatically scan the specified package for beans
}

