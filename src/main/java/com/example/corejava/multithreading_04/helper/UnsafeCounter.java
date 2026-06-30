package com.example.corejava.multithreading_04.helper;

public class UnsafeCounter {

    private int count = 0;

    // NOT synchronized
    public void increment() {

        count++;
    }

    public int getCount() {

        return count;
    }
}
