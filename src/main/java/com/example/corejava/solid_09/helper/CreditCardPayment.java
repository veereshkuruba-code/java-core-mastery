package com.example.corejava.solid_09.helper;

public class CreditCardPayment
        implements PaymentProcessor {

    @Override
    public void pay() {

        System.out.println(
                "Payment Done Using Credit Card");
    }
}