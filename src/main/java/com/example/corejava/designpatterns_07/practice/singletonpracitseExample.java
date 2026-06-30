package com.example.corejava.designpatterns_07.practice;

public class singletonpracitseExample {
    public static void main(String[] args) {

        SingletonPractise singletonPractise = SingletonPractise.getInstance();
        SingletonPractise singletonPractise1 =SingletonPractise.getInstance();

        System.out.println(" is same = "+ (singletonPractise==singletonPractise1));
    }
}
