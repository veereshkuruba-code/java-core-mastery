package com.example.corejava.strings_02;

import java.util.StringJoiner;

/**
 * =========================================================
 * Topic: StringJoiner
 * =========================================================
 *
 * 1. Definition
 *
 * StringJoiner is used to join multiple
 * strings using delimiter.
 *
 * Introduced in Java 8.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Creating CSV data:
 *
 * Java,Spring,Docker,Kubernetes
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Introduced in Java 8.
 *
 * 2. Used to join strings efficiently.
 *
 * 3. Supports:
 * - delimiter
 * - prefix
 * - suffix
 *
 * 4. Commonly used for:
 * - CSV generation
 * - formatting output
 * - API response formatting
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is StringJoiner?
 * Answer:
 * Utility class used to join strings.
 *
 * Q2. Which package contains StringJoiner?
 * Answer:
 * java.util
 *
 * Q3. Which Java version introduced StringJoiner?
 * Answer:
 * Java 8
 *
 * Q4. Advantages of StringJoiner?
 * Answer:
 * - Cleaner code
 * - Better readability
 * - Delimiter support
 *
 * Q5. Difference between
 * StringJoiner and StringBuilder?
 *
 * StringJoiner:
 * Specialized for joining strings.
 *
 * StringBuilder:
 * General-purpose mutable string.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Internally StringJoiner uses:
 * - StringBuilder
 *
 * Maintains:
 * - delimiter
 * - prefix
 * - suffix
 *
 * =========================================================
 *
 * 6. Time Complexity
 *
 * add() :
 * O(1)
 *
 * toString() :
 * O(n)
 *
 * =========================================================
 *
 * 7. Code Example
 *
 * Demonstrates:
 * - delimiter
 * - prefix
 * - suffix
 * - joining strings
 *
 * =========================================================
 *
 * 8. Output
 *
 * Technologies :
 * [Java, Spring Boot, Docker, Kubernetes]
 *
 * =========================================================
 */

public class StringJoinerExample {

    public static void main(String[] args) {

        StringJoiner stringJoiner =
                new StringJoiner(
                        ", ",
                        "[",
                        "]"
                );

        stringJoiner.add("Java");
        stringJoiner.add("Spring Boot");
        stringJoiner.add("Docker");
        stringJoiner.add("Kubernetes");

        System.out.println(
                "Technologies : "
                        + stringJoiner
        );

        StringJoiner joiner= new StringJoiner(", ","{","}");

        joiner.add("1");
        joiner.add("2");
        joiner.add("3");
        System.out.println("joiner-->"+joiner);
    }
}