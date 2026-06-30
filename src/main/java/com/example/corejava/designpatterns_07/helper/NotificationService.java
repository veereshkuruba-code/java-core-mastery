package com.example.corejava.designpatterns_07.helper;

public class NotificationService {

    private final MessageService messageService;

    public NotificationService(
            MessageService messageService) {

        this.messageService = messageService;
    }

    public void sendNotification() {

        messageService.sendMessage();
    }
}