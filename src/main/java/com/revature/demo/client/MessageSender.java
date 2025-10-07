package com.revature.demo.client;

import com.revature.demo.services.MessageService;

public class MessageSender {

    private MessageService messageService;

    // Setter for dependency injection
    public void setMessageService(MessageService messageService) {
        this.messageService = messageService;
    }

    public void processMessage() {
        String msg = messageService.getMessage();
        messageService.sendMessage(msg);
    }
}