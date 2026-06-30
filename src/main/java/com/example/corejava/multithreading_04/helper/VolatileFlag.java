package com.example.corejava.multithreading_04.helper;

import lombok.Data;

@Data
public class VolatileFlag {

    private volatile boolean running = true;
}