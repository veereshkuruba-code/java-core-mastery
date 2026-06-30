package com.example.corejava.designpatterns_07.helper;

/**
 * Thread Safe Lazy Singleton
 */
public class Singleton {

    private static Singleton instance;

    private Singleton() {

    }

    public static synchronized Singleton getInstance() {

        if (instance == null) {

            instance = new Singleton();
        }

        return instance;
    }
}