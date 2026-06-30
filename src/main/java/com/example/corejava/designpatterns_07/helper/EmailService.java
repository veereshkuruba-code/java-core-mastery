package com.example.corejava.designpatterns_07.helper;

public class EmailService
        implements MessageService {

    @Override
    public void sendMessage() {

        System.out.println(
                "Email Notification Sent"
        );
    }
}