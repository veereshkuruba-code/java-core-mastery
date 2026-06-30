package com.example.corejava.multithreading_04.helper;

public class MyThread extends Thread {

    @Override
    public void run() {

        System.out.println(
                "Child Thread Running : "
                        + Thread.currentThread().getName()
        );
        System.out.println("thres details "+Thread.currentThread().getName());
    }
}