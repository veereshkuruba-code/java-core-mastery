package com.example.corejava.serialization_10.helper;

/**
 * Non-Serializable Parent Class
 */
public class Person {

    protected String country;

    public Person() {

        System.out.println(
                "Parent Constructor Invoked"
        );

        this.country = "India";
    }
}