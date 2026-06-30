package com.example.corejava.solid_09.helper;

public class EmailNotificationService
        implements NotificationService {

    @Override
    public void sendNotification() {

        System.out.println(
                "Sending Email Notification"
        );
    }
}