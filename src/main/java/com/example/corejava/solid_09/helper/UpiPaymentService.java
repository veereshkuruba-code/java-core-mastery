package com.example.corejava.solid_09.helper;

public class UpiPaymentService implements  PaymentService{
    @Override
    public void pay() {
        System.out.println("paying through upi");
    }
}
