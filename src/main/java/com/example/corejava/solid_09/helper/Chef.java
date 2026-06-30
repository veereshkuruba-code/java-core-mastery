package com.example.corejava.solid_09.helper;

public class Chef
        implements CookingWorker {

    @Override
    public void cook() {

        System.out.println(
                "Cooking Food"
        );
    }
}