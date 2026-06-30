package com.example.corejava.exceptions_06;

/**
 * =========================================================
 * Topic: Exception Hierarchy Example
 * =========================================================
 *
 * 1. Definition
 *
 * Exception Handling is a mechanism to handle
 * runtime errors gracefully without terminating
 * the application unexpectedly.
 *
 * In Java, all exceptions and errors are derived
 * from the Throwable class.
 *
 * Exception Hierarchy:
 *
 * Throwable
 *    |
 *    +---- Error
 *    |
 *    +---- Exception
 *
 * 2. Real-world Example
 *
 * Consider an ATM Machine.
 *
 * Normal Scenario:
 * User enters valid PIN.
 *
 * Exceptional Scenario:
 * User enters invalid PIN.
 *
 * Instead of crashing, the system handles
 * the error gracefully.
 *
 * 3. Important Notes
 *
 * Root Class:
 *
 * Throwable
 *
 * Two Major Categories:
 *
 * 1. Error
 * 2. Exception
 *
 * Errors:
 *
 * OutOfMemoryError
 * StackOverflowError
 *
 * Exceptions:
 *
 * IOException
 * SQLException
 * RuntimeException
 *
 * Runtime Exceptions:
 *
 * NullPointerException
 * ArithmeticException
 * NumberFormatException
 * ArrayIndexOutOfBoundsException
 *
 * 4. Interview Questions
 *
 * Q1: What is the root class of Exception Hierarchy?
 *
 * Answer:
 *
 * Throwable
 *
 * Q2: Difference between Error and Exception?
 *
 * Answer:
 *
 * Error:
 * - Serious JVM issues
 * - Usually not recoverable
 *
 * Exception:
 * - Application-level problems
 * - Can be handled
 *
 * Q3: What is RuntimeException?
 *
 * Answer:
 *
 * Parent class of unchecked exceptions.
 *
 * Q4: Is Error checked or unchecked?
 *
 * Answer:
 *
 * Unchecked.
 *
 * Q5: Can we catch Error?
 *
 * Answer:
 *
 * Yes, but generally not recommended.
 *
 * 5. Internal Working
 *
 * Object
 *    |
 * Throwable
 *    |
 * +-----------+
 * |           |
 * Error   Exception
 *              |
 *      RuntimeException
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -------------------------------------
 *
 * Throwable Object
 *      |
 *      +---- Error
 *      |
 *      +---- Exception
 *
 * -------------------------------------
 *
 * 7. Time Complexity
 *
 * Exception Creation -> O(1)
 * Exception Handling -> O(1)
 *
 * Actual stack trace generation may
 * add additional overhead.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Exception is the root class.
 *
 * False.
 *
 * Throwable is the root class.
 *
 * Trap 2:
 * Error should always be caught.
 *
 * False.
 *
 * Trap 3:
 * RuntimeException is checked.
 *
 * False.
 *
 * Trap 4:
 * All exceptions are recoverable.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Throwable
 * - Exception
 * - RuntimeException
 * - Error
 *
 * 10. Output
 *
 * Throwable Class
 * java.lang.Throwable
 *
 * Exception Class
 * java.lang.Exception
 *
 * RuntimeException Class
 * java.lang.RuntimeException
 *
 * Error Class
 * java.lang.Error
 *
 * =========================================================
 */
public class ExceptionHierarchyExample {

    public static void main(String[] args) {

        System.out.println("Throwable Class");
        System.out.println(Throwable.class.getName());

        System.out.println("\nException Class");
        System.out.println(Exception.class.getName());

        System.out.println("\nRuntimeException Class");
        System.out.println(RuntimeException.class.getName());

        System.out.println("\nError Class");
        System.out.println(Error.class.getName());
    }
}