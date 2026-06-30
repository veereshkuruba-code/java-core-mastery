package com.example.corejava.solid_09.helper;

public class FakePaymentService implements PaymentService{
    @Override
    public void pay() {
        throw new UnsupportedOperationException("Payment Not Supported");
    }

    //Don't implement the interface if you cannot honor the contract.
}
