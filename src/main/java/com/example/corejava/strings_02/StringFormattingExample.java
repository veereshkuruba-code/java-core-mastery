package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: String Formatting
 * =========================================================
 *
 * 1. Definition
 *
 * String formatting is used to create
 * formatted strings using placeholders.
 *
 * Java provides:
 * - String.format()
 * - printf()
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Generating:
 * - reports
 * - invoices
 * - logs
 * - formatted messages
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Common format specifiers:
 *
 * %s -> String
 * %d -> Integer
 * %f -> Floating point
 * %c -> Character
 * %b -> Boolean
 *
 * ---------------------------------------------------------
 *
 * %.2f :
 * limits decimal places to 2 digits.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is String.format()?
 * Answer:
 * Method used to create formatted strings.
 *
 * Q2. Which placeholder used for String?
 * Answer:
 * %s
 *
 * Q3. Which placeholder used for integer?
 * Answer:
 * %d
 *
 * Q4. Difference between printf()
 * and String.format()?
 *
 * printf():
 * Prints directly to console.
 *
 * String.format():
 * Returns formatted String.
 *
 * Q5. How to format decimal values?
 * Answer:
 * Using %.2f or similar format specifiers.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * String.format():
 * internally uses Formatter class.
 *
 * Parses format specifiers and
 * replaces placeholders with values.
 *
 * =========================================================
 *
 * 6. Time Complexity
 *
 * Formatting operation:
 * O(n)
 *
 * where n = formatted string length
 *
 * =========================================================
 *
 * 7. Code Example
 *
 * Demonstrates:
 * - String formatting
 * - placeholders
 * - decimal formatting
 *
 * =========================================================
 *
 * 8. Output
 *
 * Name  : Veeresh
 * Age   : 25
 * Salary: 55000.75
 *
 * =========================================================
 */

public class StringFormattingExample {

    public static void main(String[] args) {

        String name = "Veeresh";

        int age = 25;

        double salary = 55000.75678;

        String formattedString =
                String.format(
                        "Name  : %s%nAge   : %d%nSalary: %.3f",
                        name,
                        age,
                        salary
                );

        System.out.println(formattedString);
    }
}