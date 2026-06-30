package com.example.corejava.designpatterns_07.helper;

/**
 * Adapter
 */
public class PaymentAdapter
        implements PaymentProcessor {

    private final PayPalPayment payPalPayment;

    public PaymentAdapter(
            PayPalPayment payPalPayment) {

        this.payPalPayment = payPalPayment;
    }

    @Override
    public void processPayment() {

        payPalPayment.makePayment();
    }
}