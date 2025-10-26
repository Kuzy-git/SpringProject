package ru.kuznetsova.SpringProject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import ru.kuznetsova.SpringProject.service.DatabaseService;

@Configuration
@Profile("dev")
public class DevConfig {

    @Bean
    public DatabaseService databaseService() {
        return new DatabaseService();
    }
}
