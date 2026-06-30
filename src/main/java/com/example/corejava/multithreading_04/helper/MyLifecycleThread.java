package com.example.corejava.multithreading_04.helper;

public  class MyLifecycleThread extends Thread {

    @Override
    public void run() {

        try {

            System.out.println(
                    "Child Thread Running..."
            );

            Thread.sleep(2000);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }
}
