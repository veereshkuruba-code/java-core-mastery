package com.example.corejava.java8_05;

import com.example.corejava.java8_05.helper.Calculator;

import java.util.Arrays;
import java.util.List;

/**
 * =========================================================
 * Topic: Method Reference Example
 * =========================================================
 *
 * 1. Definition
 *
 * Method Reference is a shorthand syntax of Lambda Expression
 * introduced in Java 8.
 *
 * Instead of writing a Lambda Expression that simply calls
 * an existing method, we can directly reference the method.
 *
 * Syntax:
 *
 * ClassName::staticMethod
 * objectReference::instanceMethod
 * ClassName::instanceMethod
 * ClassName::new
 *
 * 2. Real-world Example
 *
 * Imagine you already have a trained employee
 * who knows how to perform a task.
 *
 * Instead of teaching the task again,
 * you simply assign that employee.
 *
 * Lambda:
 * "Do this task."
 *
 * Method Reference:
 * "Use that existing employee."
 *
 * 3. Important Notes
 *
 * - Introduced in Java 8.
 * - Reduces boilerplate code.
 * - Improves readability.
 * - Works only when Lambda calls an existing method.
 * - Supports static methods.
 * - Supports instance methods.
 * - Supports constructor references.
 *
 * Types:
 *
 * 1. Static Method Reference
 *    ClassName::staticMethod
 *
 * 2. Instance Method Reference
 *    object::instanceMethod
 *
 * 3. Instance Method of Arbitrary Object
 *    ClassName::instanceMethod
 *
 * 4. Constructor Reference
 *    ClassName::new
 *
 * 4. Interview Questions
 *
 * Q1: What is Method Reference?
 *
 * Answer:
 * A shorthand notation for Lambda Expressions
 * that call existing methods.
 *
 * Q2: Why use Method Reference?
 *
 * Answer:
 * Improves readability and reduces code.
 *
 * Q3: Is Method Reference faster than Lambda?
 *
 * Answer:
 * No significant difference.
 *
 * It is mainly a readability feature.
 *
 * Q4: Can every Lambda be converted to Method Reference?
 *
 * Answer:
 * No.
 *
 * Only when Lambda directly calls an existing method.
 *
 * Q5: What are the types of Method References?
 *
 * Answer:
 *
 * - Static Method Reference
 * - Instance Method Reference
 * - Arbitrary Object Method Reference
 * - Constructor Reference
 *
 * 5. Internal Working
 *
 * Lambda:
 *
 * (a, b) -> Calculator.add(a, b)
 *
 * Method Reference:
 *
 * Calculator::add
 *
 * JVM internally creates implementation
 * for the functional interface.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 *
 * Functional Interface Reference
 *            |
 *            v
 * Method Reference
 *
 * Calculator::add
 *
 * --------------------------------------
 *
 * 7. Time Complexity
 *
 * Method Reference Creation -> O(1)
 *
 * Execution Complexity depends
 * on referenced method logic.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Method Reference is different from Lambda.
 *
 * False.
 *
 * It is simply a shorter form of Lambda.
 *
 * Trap 2:
 * Every Lambda can become Method Reference.
 *
 * False.
 *
 * Trap 3:
 * Method Reference only works for static methods.
 *
 * False.
 *
 * Instance methods are supported too.
 *
 * Trap 4:
 * Method Reference improves performance.
 *
 * False.
 *
 * Main advantage is readability.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Static Method Reference
 * - Functional Interface
 * - Cleaner Lambda Alternative
 *
 * 10. Output
 *
 * Result = 30
 *
 * =========================================================
 */
public class MethodReferenceExample {

    public static void main(String[] args) {

        Calculator calculator = MathOperations::add;

        int result = calculator.calculate(10, 20);

        System.out.println("Result = " + result);

        List<String> technologies =
                Arrays.asList(
                        "Java",
                        "Spring Boot",
                        "Docker",
                        "Kubernetes"
                );

        System.out.println("Using Lambda:");

        technologies.forEach(
                technology -> System.out.println(technology)
        );

        System.out.println("\nUsing Method Reference:");

        technologies.forEach(System.out::println);
    }

    static class MathOperations {

        public static int add(int a, int b) {

            return a + b;
        }
    }

}