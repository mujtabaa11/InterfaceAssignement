package com.revature.demo.services;

public class EmailService implements MessageService {

    @Override
    public String getMessage() {
        return "Email message content";
    }

    @Override
    public void sendMessage(String message) {
        System.out.println("Sending EMAIL: " + message);
    }
}
