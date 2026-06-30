package com.example.corejava.solid_09.helper;

public class SmsNotificationService
        implements NotificationService {

    @Override
    public void sendNotification() {

        System.out.println(
                "Sending SMS Notification"
        );
    }
}