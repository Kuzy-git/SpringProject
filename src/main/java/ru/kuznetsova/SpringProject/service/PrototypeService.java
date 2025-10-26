package ru.kuznetsova.SpringProject.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeService {
    public void doSomething() {
        System.out.println("Doing something...");
    }
}
