package com.example.corejava.oops_01;

import com.example.corejava.oops_01.helper.ImmutableStudent;

/**
 * =========================================================
 * Topic: Immutable Class
 * =========================================================
 *
 * 1. Definition
 *
 * Immutable class means object state
 * cannot be changed after object creation.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * String class in Java.
 *
 * Once created, String object cannot change.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Rules to create immutable class:
 *
 * 1. Make class final.
 * 2. Make variables private final.
 * 3. Initialize variables using constructor.
 * 4. Do not provide setters.
 * 5. Provide only getters.
 *
 * Advantages:
 * - Thread-safe
 * - Secure
 * - Easy caching
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is immutable class?
 * Answer:
 * Class whose object state cannot change.
 *
 * Q2. Why String is immutable?
 * Answer:
 * For security, caching and thread safety.
 *
 * Q3. How to create immutable class?
 * Answer:
 * - final class
 * - private final variables
 * - no setters
 *
 * Q4. Is immutable class thread-safe?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * ImmutableStudent class:
 * - final class
 * - private final variables
 * - no setters
 *
 * =========================================================
 *
 * 6. Output
 *
 * Student Id   : 101
 * Student Name : Veeresh
 *
 * =========================================================
 */

public class ImmutableClassExample {

    public static void main(String[] args) {

        ImmutableStudent student =
                new ImmutableStudent(101, "Veeresh");

        System.out.println("Student Id   : " + student.getId());
        System.out.println("Student Name : " + student.getName());
    }
}