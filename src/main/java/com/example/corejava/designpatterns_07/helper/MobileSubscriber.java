package com.example.corejava.designpatterns_07.helper;

public class MobileSubscriber
        implements Observer {

    @Override
    public void update(
            int stockPrice) {

        System.out.println(
                "\nMobile Notification:"
        );

        System.out.println(
                "Stock Price Updated To "
                        + stockPrice
        );
    }
}