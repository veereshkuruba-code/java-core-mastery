package com.example.corejava.multithreading_04.helper;

import lombok.Data;

import java.util.concurrent.atomic.AtomicInteger;

@Data
public class AtomicCounter {

    private final AtomicInteger count =
            new AtomicInteger();

    public void increment() {

        System.out.println("before count : "+count );
        count.incrementAndGet();
        System.out.println("after count : "+count );
    }

    public int getCount() {

        return count.get();
    }
}