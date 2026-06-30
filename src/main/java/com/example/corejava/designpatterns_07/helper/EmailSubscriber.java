package com.example.corejava.designpatterns_07.helper;

public class EmailSubscriber
        implements Observer {

    @Override
    public void update(
            int stockPrice) {

        System.out.println(
                "Email Notification:"
        );

        System.out.println(
                "Stock Price Updated To "
                        + stockPrice
        );
    }
}