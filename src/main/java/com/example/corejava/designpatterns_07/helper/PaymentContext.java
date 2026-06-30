package com.example.corejava.designpatterns_07.helper;

public class PaymentContext {

    private final PaymentStrategy paymentStrategy;

    public PaymentContext(
            PaymentStrategy paymentStrategy) {

        this.paymentStrategy = paymentStrategy;
    }

    public void pay() {

        paymentStrategy.pay();
    }
}