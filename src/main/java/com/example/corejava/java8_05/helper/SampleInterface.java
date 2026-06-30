package com.example.corejava.java8_05.helper;

/**
 * Functional Interface Example
 */
@FunctionalInterface
public interface SampleInterface {

    void display();

    default void defaultMethod() {

        System.out.println("Default Method");
    }

    static void staticMethod() {

        System.out.println("Static Method");
    }
}