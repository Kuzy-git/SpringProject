package ru.kuznetsova.SpringProject.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class SingletonService {
    public void doSomething() {
        System.out.println("Singleton service is doing something...");
    }
}
