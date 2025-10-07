package com.revature.demo.services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public interface MessageService {
    String getMessage();
    void sendMessage(String message);
}
