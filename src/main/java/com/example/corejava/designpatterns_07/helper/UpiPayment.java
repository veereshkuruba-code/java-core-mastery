package com.example.corejava.designpatterns_07.helper;

public class UpiPayment
        implements PaymentStrategy {

    @Override
    public void pay() {

        System.out.println(
                "Payment Done Using UPI");
    }
}