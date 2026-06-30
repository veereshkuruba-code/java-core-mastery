package com.example.corejava.designpatterns_07.practice;

public class SingletonPractise {
    private static SingletonPractise singletonPractise;

    private  SingletonPractise(){

    }

    public static  synchronized  SingletonPractise getInstance(){

        if (singletonPractise==null){
              singletonPractise = new SingletonPractise();
        }
        return singletonPractise;
    }
}
