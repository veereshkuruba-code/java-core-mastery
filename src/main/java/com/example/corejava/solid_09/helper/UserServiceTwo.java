package com.example.corejava.solid_09.helper;



public class UserServiceTwo { 



    private final NotificationService

            notificationService;



    public UserServiceTwo (

            NotificationService notificationService) {



        this.notificationService =

                notificationService;

    }



    public void registerUser() {



        notificationService

                .sendNotification();

    }

}