package com.example.corejava.solid_09.helper;

public class UpiPayment
        implements PaymentProcessor {

    @Override
    public void pay() {

        System.out.println(
                "Payment Done Using UPI");
    }
}