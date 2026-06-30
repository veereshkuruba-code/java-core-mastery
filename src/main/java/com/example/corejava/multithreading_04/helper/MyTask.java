package com.example.corejava.multithreading_04.helper;

public class MyTask implements Runnable {

    @Override
    public void run() {

        System.out.println(
                "Runnable Task Running : "
                        + Thread.currentThread().getName()
        );
    }
}