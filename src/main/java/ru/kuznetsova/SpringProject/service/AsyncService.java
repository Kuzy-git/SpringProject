package ru.kuznetsova.SpringProject.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncService {

    @Async
    public void performAsyncTask() {
        System.out.println("Performing async task...");
    }
}

