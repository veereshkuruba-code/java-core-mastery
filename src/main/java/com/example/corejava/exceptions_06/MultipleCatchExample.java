package com.example.corejava.exceptions_06;

/**
 * =========================================================
 * Topic: Multiple Catch Example
 * =========================================================
 *
 * 1. Definition
 *
 * Java allows multiple catch blocks for a single
 * try block.
 *
 * This helps handle different exception types
 * separately.
 *
 * Each catch block can contain specific logic
 * based on the exception type.
 *
 * 2. Real-world Example
 *
 * Banking Application
 *
 * Scenario 1:
 * Invalid number format.
 *
 * Scenario 2:
 * Division by zero.
 *
 * Scenario 3:
 * Unexpected exception.
 *
 * Each exception can be handled differently.
 *
 * 3. Important Notes
 *
 * Rules:
 *
 * - One try block can have multiple catch blocks.
 * - More specific exceptions must come first.
 * - Parent exception must come last.
 *
 * Correct:
 *
 * catch(ArithmeticException e)
 * catch(RuntimeException e)
 * catch(Exception e)
 *
 * Incorrect:
 *
 * catch(Exception e)
 * catch(ArithmeticException e)
 *
 * Compile-Time Error
 *
 * 4. Interview Questions
 *
 * Q1: Can a try block have multiple catch blocks?
 *
 * Answer:
 *
 * Yes.
 *
 * Q2: Why should child exceptions come before
 * parent exceptions?
 *
 * Answer:
 *
 * Parent catch block would handle the exception
 * first, making child catch blocks unreachable.
 *
 * Q3: Can Exception catch all exceptions?
 *
 * Answer:
 *
 * Yes.
 *
 * Because Exception is parent of most exceptions.
 *
 * Q4: What happens if order is incorrect?
 *
 * Answer:
 *
 * Compile-Time Error.
 *
 * Q5: Can multiple exceptions be handled in a
 * single catch block?
 *
 * Answer:
 *
 * Yes.
 *
 * catch(IOException | SQLException e)
 *
 * 5. Internal Working
 *
 * try
 *  |
 * Exception Occurs
 *  |
 * JVM Checks Catch Blocks
 *  |
 * First Matching Catch Executes
 *
 * Remaining Catch Blocks Ignored
 *
 * 6. Memory Representation
 *
 * Stack Memory
 * -----------------------------------
 *
 * try block
 *      |
 * NumberFormatException
 *      |
 * Matching catch block
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Catch Matching -> O(n)
 *
 * n = Number of catch blocks
 *
 * Usually negligible.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Exception catch should come first.
 *
 * False.
 *
 * Trap 2:
 * All catch blocks execute.
 *
 * False.
 *
 * Only matching catch executes.
 *
 * Trap 3:
 * Parent exception should come before child.
 *
 * False.
 *
 * Trap 4:
 * Multiple catch blocks require multiple try blocks.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Multiple Catch Blocks
 * - Exception Matching
 * - Parent vs Child Exception Order
 *
 * 10. Output
 *
 * Number Format Exception Handled
 *
 * =========================================================
 */
public class MultipleCatchExample {

    public static void main(String[] args) {

        try {

//            int number = Integer.parseInt("Java");
//            int number = 10/0;

            Integer number = null;
            number++;
            System.out.println(number);

        } catch (NumberFormatException exception) {

            System.out.println(
                    "Number Format Exception Handled");

        } catch (ArithmeticException exception) {

            System.out.println(
                    "Arithmetic Exception Handled");

        } catch (Exception exception) {

            System.out.println(
                    "Generic Exception Handled");
        }
    }
}