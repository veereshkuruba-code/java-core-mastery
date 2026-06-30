package com.example.corejava.oops_01.helper;

public class CreditCardPayment extends Payment {

    @Override
    public void pay() {
        System.out.println("Payment done using Credit Card");
    }
}