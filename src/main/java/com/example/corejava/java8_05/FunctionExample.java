package com.example.corejava.java8_05;

import java.util.function.Function;

/**
 * =========================================================
 * Topic: Function Example
 * =========================================================
 *
 * 1. Definition
 *
 * Function is a predefined Functional Interface
 * introduced in Java 8.
 *
 * It belongs to java.util.function package.
 *
 * Function accepts one input and produces one output.
 *
 * Signature:
 *
 * R apply(T t)
 *
 * T = Input Type
 * R = Return Type
 *
 * 2. Real-world Example
 *
 * Consider an Employee Management System.
 *
 * Input:
 * Employee Salary
 *
 * Output:
 * Bonus Salary
 *
 * Input transformed into another value.
 *
 * This is a perfect use case for Function.
 *
 * 3. Important Notes
 *
 * - Functional Interface.
 * - Takes one input.
 * - Returns one output.
 * - Used for transformation/mapping.
 * - Frequently used in Stream API.
 *
 * Package:
 *
 * java.util.function.Function
 *
 * Important Methods:
 *
 * apply()
 * andThen()
 * compose()
 * identity()
 *
 * 4. Interview Questions
 *
 * Q1: What is Function Interface?
 *
 * Answer:
 * A Functional Interface that accepts one input
 * and returns one output.
 *
 * Q2: Difference between Predicate and Function?
 *
 * Answer:
 *
 * Predicate:
 * Input -> Boolean
 *
 * Function:
 * Input -> Output
 *
 * Q3: What is the abstract method of Function?
 *
 * Answer:
 *
 * R apply(T t)
 *
 * Q4: Common use case of Function?
 *
 * Answer:
 *
 * Data Transformation
 * Mapping
 * Conversion
 *
 * Q5: What does andThen() do?
 *
 * Answer:
 * Chains another Function after current Function.
 *
 * 5. Internal Working
 *
 * Input
 *   |
 * Function
 *   |
 * apply()
 *   |
 * Output
 *
 * Example:
 *
 * 10
 *  |
 * x -> x * 2
 *  |
 * 20
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * Function<Integer,Integer>
 *            |
 *            v
 * x -> x * 2
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * Function Creation -> O(1)
 *
 * Execution depends on logic.
 *
 * Example:
 *
 * x * 2 -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Function returns boolean.
 *
 * False.
 *
 * Predicate returns boolean.
 *
 * Trap 2:
 * Function takes multiple inputs.
 *
 * False.
 *
 * Standard Function accepts one input.
 *
 * Trap 3:
 * Function cannot change data type.
 *
 * False.
 *
 * Input and output types can be different.
 *
 * Trap 4:
 * Function is only used with Streams.
 *
 * False.
 *
 * Can be used independently.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Function
 * - apply()
 * - andThen()
 *
 * 10. Output
 *
 * Double Value = 20
 *
 * Double Then Add Five = 25
 *
 * =========================================================
 */
public class FunctionExample {

    public static void main(String[] args) {

        Function<Integer, Integer> doubleValue =
                number -> number * 2;


        System.out.println(
                "Double Value = "
                        + doubleValue.apply(10));

        Function<Integer, Integer> addFive =
                number -> number + 5;

        Function<Integer, Integer> resultFunction =
                doubleValue.andThen(addFive);

        System.out.println(
                "\nDouble Then Add Five = "
                        + resultFunction.apply(10));
    }
}