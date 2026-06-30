package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: String Methods Example
 * =========================================================
 *
 * 1. Definition
 *
 * String class provides various methods
 * to manipulate and process strings.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * User input validation:
 * - checking email
 * - converting text
 * - searching text
 * - formatting names
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. String methods do not modify
 *    original object because String
 *    is immutable.
 *
 * 2. Most methods return new String object.
 *
 * 3. Frequently used methods:
 * - length()
 * - charAt()
 * - substring()
 * - contains()
 * - equals()
 * - toUpperCase()
 * - toLowerCase()
 * - trim()
 * - replace()
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Is String mutable?
 * Answer:
 * No.
 *
 * Q2. Does toUpperCase()
 * modify original string?
 * Answer:
 * No. New String created.
 *
 * Q3. Difference between
 * equals() and equalsIgnoreCase()?
 *
 * equals():
 * Case-sensitive
 *
 * equalsIgnoreCase():
 * Ignores case
 *
 * Q4. Which method returns string length?
 * Answer:
 * length()
 *
 * Q5. Which method extracts part of string?
 * Answer:
 * substring()
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * String internally stores:
 * - character array
 *
 * Methods like:
 * - substring()
 * - replace()
 * - concat()
 *
 * create new String objects.
 *
 * =========================================================
 *
 * 6. Time Complexity
 *
 * length()        -> O(1)
 * charAt()        -> O(1)
 * equals()        -> O(n)
 * substring()     -> O(n)
 * contains()      -> O(n)
 * replace()       -> O(n)
 *
 * =========================================================
 *
 * 7. Code Example
 *
 * Demonstrates commonly used
 * String methods.
 *
 * =========================================================
 *
 * 8. Output
 *
 * Length          : 16
 * Character        : a
 * Upper Case       : JAVA PROGRAMMING
 * Lower Case       : java programming
 * Contains Java    : true
 * Substring        : Java
 * Replace          : Java Coding
 * Trim             : Java
 *
 * =========================================================
 */

public class StringMethodsExample {

    public static void main(String[] args) {

        String str = "Java Programming";

        // length()
        System.out.println(
                "Length          : " + str.length()
        );

        System.out.println();

        // charAt()
        System.out.println(
                "Character        : " + str.charAt(1)
        );

        System.out.println();

        // toUpperCase()
        System.out.println(
                "Upper Case       : "
                        + str.toUpperCase()
        );

        System.out.println();

        // toLowerCase()
        System.out.println(
                "Lower Case       : "
                        + str.toLowerCase()
        );

        System.out.println();

        // contains()
        System.out.println(
                "Contains Java    : "
                        + str.contains("Java")
        );

        System.out.println();

        // substring()
        System.out.println(
                "Substring        : "
                        + str.substring(0, 4)
        );

        System.out.println();

        // replace()
        System.out.println(
                "Replace          : "
                        + str.replace(
                        "Programming",
                        "Coding"
                )
        );

        System.out.println();

        // trim()
        String trimExample = "   Java   ";

        System.out.println(
                "Trim             : "
                        + trimExample.trim()
        );
    }
}