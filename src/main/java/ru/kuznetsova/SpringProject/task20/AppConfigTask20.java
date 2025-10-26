package ru.kuznetsova.SpringProject.task20;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.example")
public class AppConfigTask20 {
    // Spring will automatically scan for beans in the specified package
}
