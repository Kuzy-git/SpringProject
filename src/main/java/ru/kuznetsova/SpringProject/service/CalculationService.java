package ru.kuznetsova.SpringProject.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
public class CalculationService {

    @Cacheable("sq")
    public int square(int x){ try { Thread.sleep(500); } catch(Exception e){} return x*x; }
}

