package com.example.corejava.multithreading_04.helper;

public class Counter {

    private int count = 0;

    public synchronized void increment() {
        System.out.println(count);
        count++;
    }

    public int getCount() {

        return count;
    }
}
