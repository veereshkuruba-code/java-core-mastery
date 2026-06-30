package com.example.corejava.java8_05;

import com.example.corejava.java8_05.helper.Calculator;
import com.example.corejava.java8_05.helper.samleInterface;

/**
 * =========================================================
 * Topic: Lambda Expression Example
 * =========================================================
 *
 * 1. Definition
 *
 * Lambda Expression was introduced in Java 8.
 *
 * It provides a concise way to implement
 * functional interfaces.
 *
 * Lambda expression eliminates the need for
 * anonymous inner classes in many scenarios.
 *
 * Syntax:
 *
 * (parameters) -> expression
 *
 * or
 *
 * (parameters) -> {
 *     statements
 * }
 *
 * 2. Real-world Example
 *
 * Consider a Remote Control.
 *
 * The remote only needs an action:
 *
 * Turn ON TV
 *
 * Instead of creating a complete class,
 * we directly provide the behavior.
 *
 * Functional Interface = Contract
 * Lambda = Implementation
 *
 * 3. Important Notes
 *
 * - Introduced in Java 8.
 * - Used with Functional Interfaces.
 * - Reduces boilerplate code.
 * - Improves readability.
 * - Supports functional programming style.
 *
 * Examples:
 *
 * () -> System.out.println("Hello");
 *
 * (a, b) -> a + b;
 *
 * x -> x * x;
 *
 * 4. Interview Questions
 *
 * Q1: What is Lambda Expression?
 *
 * Answer:
 * A concise way to provide implementation
 * for a functional interface.
 *
 * Q2: What is required for Lambda Expression?
 *
 * Answer:
 * Functional Interface.
 *
 * Q3: Can Lambda be used with normal interfaces?
 *
 * Answer:
 * No.
 *
 * It requires exactly one abstract method.
 *
 * Q4: Why were Lambda Expressions introduced?
 *
 * Answer:
 * To reduce boilerplate code and support
 * functional programming.
 *
 * Q5: Can Lambda access local variables?
 *
 * Answer:
 * Yes.
 *
 * Local variables must be final or
 * effectively final.
 *
 * 5. Internal Working
 *
 * Before Java 8:
 *
 * Functional Interface
 *         |
 * Anonymous Class
 *         |
 * Implementation
 *
 * Java 8:
 *
 * Functional Interface
 *         |
 * Lambda Expression
 *         |
 * Implementation
 *
 * JVM internally creates implementation
 * using invokedynamic.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 *
 * Functional Interface Reference
 *             |
 *             v
 * Lambda Implementation
 *
 * --------------------------------------
 *
 * Lambda object creation is optimized by JVM.
 *
 * 7. Time Complexity
 *
 * Lambda execution depends on the logic.
 *
 * Lambda creation -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Lambda can be used with any interface.
 *
 * False.
 *
 * Functional Interface required.
 *
 * Trap 2:
 * Lambda creates a new feature separate
 * from interfaces.
 *
 * False.
 *
 * It works with functional interfaces.
 *
 * Trap 3:
 * Lambda can modify local variables freely.
 *
 * False.
 *
 * Variables must be effectively final.
 *
 * Trap 4:
 * Lambda and Anonymous Class are identical.
 *
 * False.
 *
 * Internal implementation differs.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Functional Interface
 * - Lambda Expression
 * - Simplified implementation
 *
 * 10. Output
 *
 * Addition Result = 30
 *
 * =========================================================
 */
public class LambdaExpressionExample {

    public static void main(String[] args) {

        Calculator calculator = (a, b) -> a + b;

//        int result = calculator.add(10, 20);

//        System.out.println("Addition Result = " + result);

        samleInterface  samleInterface1=(str)->{
            System.out.println("lamda exression : "+str);
        };

        samleInterface1.sampleMethod("hii veeresh");
    }


}