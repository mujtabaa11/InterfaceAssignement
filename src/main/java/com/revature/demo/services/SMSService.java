package com.revature.demo.services;


public class SMSService implements MessageService {

    @Override
    public String getMessage() {
        return "SMS message content";
    }

    @Override
    public void sendMessage(String message) {
        System.out.println("Sending SMS: " + message);
    }
}
