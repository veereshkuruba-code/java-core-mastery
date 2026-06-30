package com.example.corejava.oops_01.helper;

public class Car {

    // Composition
    private Engine engine = new Engine();

    public void startCar() {

        System.out.println("Car is starting");

        engine.start();
    }
}