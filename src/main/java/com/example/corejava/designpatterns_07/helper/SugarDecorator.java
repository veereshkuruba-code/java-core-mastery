package com.example.corejava.designpatterns_07.helper;

public class SugarDecorator
        extends CoffeeDecorator {

    public SugarDecorator(
            Coffee coffee) {

        super(coffee);
    }

    @Override
    public String getDescription() {

        return coffee.getDescription()
                + " + Sugar";
    }
}