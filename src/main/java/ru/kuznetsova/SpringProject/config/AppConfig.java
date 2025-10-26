package ru.kuznetsova.SpringProject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.kuznetsova.SpringProject.service.DatabaseService;

@Configuration
public class AppConfig {

    @Bean
    public DatabaseService databaseService() {
        return new DatabaseService();
    }
}
