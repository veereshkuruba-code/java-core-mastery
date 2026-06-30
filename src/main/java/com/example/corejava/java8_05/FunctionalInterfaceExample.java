package com.example.corejava.java8_05;


import com.example.corejava.java8_05.helper.SampleInterface;

/**
 * =========================================================
 * Topic: Functional Interface Example
 * =========================================================
 *
 * 1. Definition
 *
 * A Functional Interface is an interface that contains
 * exactly one abstract method.
 *
 * Functional Interfaces are the foundation of
 * Lambda Expressions in Java 8.
 *
 * Java provides @FunctionalInterface annotation
 * to indicate a functional interface.
 *
 * Examples:
 *
 * Runnable
 * Callable
 * Comparator
 * Predicate
 * Function
 * Consumer
 * Supplier
 *
 * 2. Real-world Example
 *
 * Consider a TV Remote.
 *
 * The remote has one primary action:
 *
 * Turn ON TV
 *
 * Since there is only one action,
 * it behaves like a Functional Interface.
 *
 * Functional Interface
 *          |
 *          +---- One Abstract Method
 *
 * 3. Important Notes
 *
 * - Introduced in Java 8.
 * - Must contain exactly one abstract method.
 * - Can contain multiple default methods.
 * - Can contain multiple static methods.
 * - Supports Lambda Expressions.
 *
 * Example:
 *
 * @FunctionalInterface
 * interface Calculator {
 *     int add(int a, int b);
 * }
 *
 * 4. Interview Questions
 *
 * Q1: What is a Functional Interface?
 *
 * Answer:
 * An interface having exactly one abstract method.
 *
 * Q2: Is @FunctionalInterface mandatory?
 *
 * Answer:
 * No.
 *
 * It is optional but recommended.
 *
 * Q3: Can Functional Interface have default methods?
 *
 * Answer:
 * Yes.
 *
 * Q4: Can Functional Interface have static methods?
 *
 * Answer:
 * Yes.
 *
 * Q5: Why are Functional Interfaces important?
 *
 * Answer:
 * They enable Lambda Expressions.
 *
 * Q6: Name some predefined Functional Interfaces.
 *
 * Answer:
 *
 * Runnable
 * Callable
 * Predicate
 * Function
 * Consumer
 * Supplier
 *
 * 5. Internal Working
 *
 * Functional Interface
 *          |
 * Lambda Expression
 *          |
 * JVM creates implementation
 *
 * Example:
 *
 * SampleInterface sample =
 *      () -> System.out.println("Hello");
 *
 * JVM internally generates implementation.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 *
 * SampleInterface Reference
 *            |
 *            v
 * Lambda Implementation
 *
 * --------------------------------------
 *
 * 7. Time Complexity
 *
 * Interface creation -> O(1)
 * Lambda execution -> Depends on logic
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Functional Interface can have multiple
 * abstract methods.
 *
 * False.
 *
 * Trap 2:
 * @FunctionalInterface is mandatory.
 *
 * False.
 *
 * Trap 3:
 * Functional Interface cannot have
 * default methods.
 *
 * False.
 *
 * Trap 4:
 * Lambda works without Functional Interface.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Functional Interface
 * - Lambda Expression
 * - Abstract Method Implementation
 *
 * 10. Output
 *
 * Learning Java 8 Functional Interfaces
 *
 * =========================================================
 */
public class FunctionalInterfaceExample {

    public static void main(String[] args) {

        SampleInterface sample =
                () -> System.out.println(
                        "Learning Java 8 Functional Interfaces");

        sample.display();
        sample.defaultMethod();
        SampleInterface.staticMethod();

    }
}