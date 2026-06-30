package com.example.corejava.strings_02;

import java.util.StringTokenizer;

/**
 * =========================================================
 * Topic: StringTokenizer
 * =========================================================
 *
 * 1. Definition
 *
 * StringTokenizer is used to split
 * string into multiple tokens.
 *
 * Tokens are separated using delimiter.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Splitting CSV data:
 *
 * Java,Spring,Docker,Kubernetes
 *
 * into individual values.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Present in java.util package.
 *
 * 2. Used for tokenizing strings.
 *
 * 3. Default delimiter:
 *    whitespace
 *
 * 4. Can use custom delimiter.
 *
 * 5. Legacy class.
 *
 * Modern alternative:
 * split() method.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is StringTokenizer?
 * Answer:
 * Utility class used to split strings
 * into tokens.
 *
 * Q2. Which package contains
 * StringTokenizer?
 * Answer:
 * java.util
 *
 * Q3. Default delimiter used by
 * StringTokenizer?
 * Answer:
 * Whitespace.
 *
 * Q4. Modern replacement for
 * StringTokenizer?
 * Answer:
 * split() method.
 *
 * Q5. Difference between split()
 * and StringTokenizer?
 *
 * split():
 * - uses regex
 * - more powerful
 *
 * StringTokenizer:
 * - simpler
 * - faster for basic tokenization
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * StringTokenizer internally:
 * - traverses string
 * - separates tokens based on delimiter
 *
 * Does not use regex internally.
 *
 * =========================================================
 *
 * 6. Time Complexity
 *
 * Token traversal:
 * O(n)
 *
 * =========================================================
 *
 * 7. Code Example
 *
 * Demonstrates:
 * - tokenization
 * - custom delimiter
 * - token traversal
 *
 * =========================================================
 *
 * 8. Output
 *
 * Token : Java
 * Token : Spring Boot
 * Token : Docker
 * Token : Kubernetes
 *
 * =========================================================
 */

public class StringTokenizerExample {

    public static void main(String[] args) {

        String technologies =
                "Java,Spring Boot,Docker,Kubernetes";

        StringTokenizer stringTokenizer =
                new StringTokenizer(
                        technologies,
                        ","
                );

        while (stringTokenizer.hasMoreTokens()) {

            System.out.println(
                    "Token : "
                            + stringTokenizer.nextToken()
            );
        }
    }
}