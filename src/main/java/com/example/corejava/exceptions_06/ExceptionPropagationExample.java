package com.example.corejava.exceptions_06;

/**
 * =========================================================
 * Topic: Exception Propagation Example
 * =========================================================
 *
 * 1. Definition
 *
 * Exception Propagation is the process by which
 * an exception travels from the method where it
 * occurred to the calling methods until it is
 * handled.
 *
 * If a method does not handle an exception,
 * JVM propagates it to the caller.
 *
 * This continues until:
 *
 * - Exception is handled
 * OR
 * - JVM terminates the program
 *
 * 2. Real-world Example
 *
 * Consider a Banking Application.
 *
 * Controller
 *     |
 * Service
 *     |
 * Repository
 *
 * Repository throws exception.
 *
 * Service does not handle it.
 *
 * Controller handles it.
 *
 * This is Exception Propagation.
 *
 * 3. Important Notes
 *
 * Exception travels upward through
 * the method call stack.
 *
 * Propagation Flow:
 *
 * method3()
 *      |
 * method2()
 *      |
 * method1()
 *      |
 * main()
 *
 * Runtime Exceptions:
 *
 * Automatically propagated.
 *
 * Checked Exceptions:
 *
 * Must be declared using throws.
 *
 * 4. Interview Questions
 *
 * Q1: What is Exception Propagation?
 *
 * Answer:
 *
 * Process of passing exception from called
 * method to calling method.
 *
 * Q2: Does propagation occur for checked exceptions?
 *
 * Answer:
 *
 * Yes.
 *
 * Using throws declaration.
 *
 * Q3: Does propagation occur for RuntimeException?
 *
 * Answer:
 *
 * Yes.
 *
 * Automatically.
 *
 * Q4: What happens if nobody handles exception?
 *
 * Answer:
 *
 * JVM terminates program and prints stack trace.
 *
 * Q5: In which direction does propagation happen?
 *
 * Answer:
 *
 * Bottom to top through call stack.
 *
 * 5. Internal Working
 *
 * main()
 *    |
 * method1()
 *    |
 * method2()
 *    |
 * method3()
 *
 * Exception Occurs
 *       ↑
 *       ↑
 *       ↑
 * Propagation
 *
 * catch block
 *
 * 6. Memory Representation
 *
 * Stack Memory
 * -----------------------------------
 *
 * main()
 *   |
 * method1()
 *   |
 * method2()
 *   |
 * method3()
 *      |
 * ArithmeticException
 *
 * Propagates Upward
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Exception Propagation -> O(n)
 *
 * n = stack depth
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Exception moves downward.
 *
 * False.
 *
 * It moves upward.
 *
 * Trap 2:
 * Only checked exceptions propagate.
 *
 * False.
 *
 * Runtime exceptions also propagate.
 *
 * Trap 3:
 * Propagation means exception is handled.
 *
 * False.
 *
 * It only travels upward.
 *
 * Trap 4:
 * JVM handles all exceptions automatically.
 *
 * False.
 *
 * Unhandled exceptions terminate application.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Exception Propagation
 * - Call Stack Flow
 * - Exception Handling at Top Level
 *
 * 10. Output
 *
 * method1()
 * method2()
 * method3()
 *
 * Exception Handled In Main
 * / by zero
 *
 * =========================================================
 */
public class ExceptionPropagationExample {

    public static void main(String[] args) {

        try {

            method1();

        } catch (ArithmeticException exception) {

            System.out.println(
                    "\nException Handled In Main");

            System.out.println(
                    exception.getMessage());
        }
    }

    private static void method1() {

        System.out.println("method1()");

        method2();
    }

    private static void method2() {

        System.out.println("method2()");

        method3();
    }

    private static void method3() {

        System.out.println("method3()");

        int result = 10 / 0;

        System.out.println(result);
    }
}