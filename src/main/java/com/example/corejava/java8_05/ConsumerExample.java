package com.example.corejava.java8_05;

import java.util.function.Consumer;

/**
 * =========================================================
 * Topic: Consumer Example
 * =========================================================
 *
 * 1. Definition
 *
 * Consumer is a predefined Functional Interface
 * introduced in Java 8.
 *
 * It belongs to java.util.function package.
 *
 * Consumer accepts one input and performs an operation.
 *
 * It does NOT return any result.
 *
 * Signature:
 *
 * void accept(T t)
 *
 * 2. Real-world Example
 *
 * Consider sending an email.
 *
 * Input:
 * User Email Address
 *
 * Action:
 * Send Email
 *
 * Output:
 * No return value
 *
 * Consumer consumes data and performs an action.
 *
 * 3. Important Notes
 *
 * - Functional Interface.
 * - Accepts one input.
 * - Returns nothing.
 * - Mostly used for processing data.
 * - Frequently used with forEach().
 *
 * Package:
 *
 * java.util.function.Consumer
 *
 * Important Methods:
 *
 * accept()
 * andThen()
 *
 * 4. Interview Questions
 *
 * Q1: What is Consumer?
 *
 * Answer:
 * A Functional Interface that accepts one input
 * and performs an operation without returning a value.
 *
 * Q2: What is the abstract method of Consumer?
 *
 * Answer:
 *
 * void accept(T t)
 *
 * Q3: Difference between Function and Consumer?
 *
 * Answer:
 *
 * Function:
 * Input -> Output
 *
 * Consumer:
 * Input -> No Output
 *
 * Q4: Common use case of Consumer?
 *
 * Answer:
 *
 * Logging
 * Printing
 * Sending Notifications
 * Processing Data
 *
 * Q5: What does andThen() do?
 *
 * Answer:
 * Chains multiple Consumer operations.
 *
 * 5. Internal Working
 *
 * Input
 *   |
 * Consumer
 *   |
 * accept()
 *   |
 * Action Performed
 *
 * Example:
 *
 * "Java"
 *    |
 * Print
 *    |
 * Output
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * Consumer<String>
 *          |
 *          v
 * name -> print(name)
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * Consumer Creation -> O(1)
 *
 * Execution depends on operation.
 *
 * Example:
 *
 * Printing -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Consumer returns a value.
 *
 * False.
 *
 * Trap 2:
 * Consumer and Function are same.
 *
 * False.
 *
 * Trap 3:
 * Consumer takes no arguments.
 *
 * False.
 *
 * Trap 4:
 * Consumer is only used with Streams.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Consumer
 * - accept()
 * - andThen()
 *
 * 10. Output
 *
 * Java 8
 * Learning Consumer Interface
 *
 * =========================================================
 */
public class ConsumerExample {

    public static void main(String[] args) {

        Consumer<String> print =
                text -> System.out.println(text);

        Consumer<String> message =
                text -> System.out.println(
                        "Learning Consumer Interface");

        print.accept("Java 8");

        System.out.println();

        Consumer<String> combinedConsumer =
                print.andThen(message);

        combinedConsumer.accept("Java 8123");
    }
}