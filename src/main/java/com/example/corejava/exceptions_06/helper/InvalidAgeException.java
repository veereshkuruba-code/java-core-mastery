package com.example.corejava.exceptions_06.helper;

/**
 * Custom Checked Exception
 */
public class InvalidAgeException
        extends Exception {

    public InvalidAgeException(String message) {

        super(message);
    }
}