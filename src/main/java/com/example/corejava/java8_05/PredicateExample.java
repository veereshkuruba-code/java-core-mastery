package com.example.corejava.java8_05;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/**
 * =========================================================
 * Topic: Predicate Example
 * =========================================================
 *
 * 1. Definition
 *
 * Predicate is a predefined Functional Interface
 * introduced in Java 8.
 *
 * It belongs to java.util.function package.
 *
 * Predicate accepts one input and returns
 * a boolean result.
 *
 * Signature:
 *
 * boolean test(T t)
 *
 * 2. Real-world Example
 *
 * Consider an HR system.
 *
 * Requirement:
 *
 * Find employees whose salary is greater than 50000.
 *
 * Input:
 * Employee Salary
 *
 * Output:
 * true / false
 *
 * This is a perfect use case for Predicate.
 *
 * 3. Important Notes
 *
 * - Functional Interface.
 * - Takes one argument.
 * - Returns boolean.
 * - Used heavily in Stream API.
 * - Commonly used for filtering.
 *
 * Package:
 *
 * java.util.function.Predicate
 *
 * Important Methods:
 *
 * test()
 * and()
 * or()
 * negate()
 *
 * 4. Interview Questions
 *
 * Q1: What is Predicate?
 *
 * Answer:
 * A Functional Interface that accepts one input
 * and returns true or false.
 *
 * Q2: Which package contains Predicate?
 *
 * Answer:
 * java.util.function
 *
 * Q3: What is the abstract method of Predicate?
 *
 * Answer:
 *
 * boolean test(T t)
 *
 * Q4: Common use case of Predicate?
 *
 * Answer:
 *
 * Filtering data.
 *
 * Q5: Can Predicates be combined?
 *
 * Answer:
 * Yes.
 *
 * Using:
 *
 * and()
 * or()
 * negate()
 *
 * 5. Internal Working
 *
 * Input
 *   |
 * Predicate
 *   |
 * test()
 *   |
 * true / false
 *
 * Example:
 *
 * number > 10
 *
 * Input = 15
 *
 * Output = true
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 *
 * Predicate<Integer>
 *          |
 *          v
 * number -> number > 10
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Predicate Creation -> O(1)
 *
 * Execution depends on logic.
 *
 * Example:
 *
 * number > 10 -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Predicate returns String.
 *
 * False.
 *
 * Returns boolean.
 *
 * Trap 2:
 * Predicate accepts multiple inputs.
 *
 * False.
 *
 * Only one input.
 *
 * Trap 3:
 * Predicate is not a Functional Interface.
 *
 * False.
 *
 * Trap 4:
 * Predicate is only used with Streams.
 *
 * False.
 *
 * Can be used independently.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Predicate
 * - test()
 * - Stream filtering
 *
 * 10. Output
 *
 * Is 15 Greater Than 10 ? true
 *
 * Numbers Greater Than 10
 * 15
 * 20
 * 25
 *
 * =========================================================
 */
public class PredicateExample {

    public static void main(String[] args) {

        Predicate<Integer> greaterThanTen =
                number -> number > 10;

        System.out.println(
                "Is 15 Greater Than 10 ? "
                        + greaterThanTen.test(15));

        List<Integer> numbers =
                Arrays.asList(5, 10, 15, 20, 25);

        System.out.println("\nNumbers Greater Than 10");

        numbers.stream()
                .filter(greaterThanTen)
                .forEach(System.out::println);
    }
}