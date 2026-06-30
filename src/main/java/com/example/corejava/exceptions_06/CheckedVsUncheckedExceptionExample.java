package com.example.corejava.exceptions_06;

/**
 * =========================================================
 * Topic: Checked Vs Unchecked Exception Example
 * =========================================================
 *
 * 1. Definition
 *
 * Exceptions in Java are broadly classified into:
 *
 * 1. Checked Exceptions
 * 2. Unchecked Exceptions
 *
 * Checked Exceptions:
 * Checked at compile time.
 *
 * Unchecked Exceptions:
 * Checked at runtime.
 *
 * This is one of the most frequently asked
 * Java interview questions.
 *
 * 2. Real-world Example
 *
 * Checked Exception:
 *
 * Reading a file.
 *
 * File may not exist.
 *
 * Compiler forces developer to handle it.
 *
 * -----------------------------------
 *
 * Unchecked Exception:
 *
 * Dividing by zero.
 *
 * Programmer mistake.
 *
 * JVM throws exception at runtime.
 *
 * 3. Important Notes
 *
 * Checked Exceptions:
 *
 * Parent:
 * Exception
 *
 * Examples:
 *
 * IOException
 * SQLException
 * FileNotFoundException
 * ParseException
 *
 * Compiler forces handling using:
 *
 * try-catch
 *
 * OR
 *
 * throws
 *
 * -----------------------------------
 *
 * Unchecked Exceptions:
 *
 * Parent:
 * RuntimeException
 *
 * Examples:
 *
 * NullPointerException
 * ArithmeticException
 * NumberFormatException
 * ArrayIndexOutOfBoundsException
 * IllegalArgumentException
 *
 * Compiler does NOT force handling.
 *
 * 4. Interview Questions
 *
 * Q1: Difference between Checked and Unchecked Exception?
 *
 * Answer:
 *
 * Checked:
 * Compile-time checking.
 *
 * Unchecked:
 * Runtime checking.
 *
 * Q2: Parent class of Checked Exceptions?
 *
 * Answer:
 *
 * Exception
 *
 * (excluding RuntimeException hierarchy)
 *
 * Q3: Parent class of Unchecked Exceptions?
 *
 * Answer:
 *
 * RuntimeException
 *
 * Q4: Does compiler force handling of
 * RuntimeException?
 *
 * Answer:
 *
 * No.
 *
 * Q5: Which is better?
 *
 * Answer:
 *
 * Neither.
 *
 * Use according to requirement.
 *
 * 5. Internal Working
 *
 * Checked Exception
 *
 * Compile Time
 *      |
 * Compiler Check
 *      |
 * Must Handle
 *
 * -----------------------------------
 *
 * Unchecked Exception
 *
 * Runtime
 *      |
 * JVM Detects
 *      |
 * Exception Thrown
 *
 * 6. Memory Representation
 *
 * Stack Memory
 * ------------------------------------
 *
 * main()
 *      |
 * Checked Exception
 *      |
 * Compiler Validation
 *
 * ------------------------------------
 *
 * Runtime
 *      |
 * Unchecked Exception
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * Exception Creation -> O(1)
 *
 * Exception Handling -> O(1)
 *
 * Stack trace generation may add overhead.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Checked Exceptions occur at runtime only.
 *
 * False.
 *
 * Compiler validates them.
 *
 * Trap 2:
 * RuntimeException is Checked Exception.
 *
 * False.
 *
 * Trap 3:
 * Compiler forces handling of
 * NullPointerException.
 *
 * False.
 *
 * Trap 4:
 * All Exceptions are Checked.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Checked Exception
 * - Unchecked Exception
 *
 * 10. Output
 *
 * Checked Exception Handled
 *
 * Unchecked Exception Handled
 * / by zero
 *
 * =========================================================
 */
public class CheckedVsUncheckedExceptionExample {

    public static void main(String[] args) {

        handleCheckedException();

        handleUncheckedException();
    }

    private static void handleCheckedException() {

        try {

            throw new Exception(
                    "Checked Exception Example"
            );

        } catch (Exception exception) {

            System.out.println(
                    "Checked Exception Handled"
            );
        }
    }

    private static void handleUncheckedException() {

        try {

            int result = 10 / 0;

            System.out.println(result);

        } catch (ArithmeticException exception) {

            System.out.println(
                    "\nUnchecked Exception Handled"
            );

            System.out.println(
                    exception.getMessage()
            );
        }
    }
}