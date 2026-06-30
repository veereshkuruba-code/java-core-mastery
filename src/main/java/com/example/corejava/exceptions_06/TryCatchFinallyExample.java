package com.example.corejava.exceptions_06;

/**
 * =========================================================
 * Topic: Try Catch Finally Example
 * =========================================================
 *
 * 1. Definition
 *
 * Java provides try, catch, and finally blocks
 * to handle exceptions gracefully.
 *
 * try:
 * Contains risky code.
 *
 * catch:
 * Handles exceptions.
 *
 * finally:
 * Executes regardless of exception occurrence.
 *
 * Syntax:
 *
 * try {
 *     // risky code
 * }
 * catch(Exception e) {
 *     // handling
 * }
 * finally {
 *     // cleanup
 * }
 *
 * 2. Real-world Example
 *
 * Consider ATM Cash Withdrawal.
 *
 * try:
 * Withdraw money.
 *
 * catch:
 * Handle errors.
 *
 * finally:
 * Close ATM session.
 *
 * 3. Important Notes
 *
 * try:
 * - Mandatory when using catch/finally.
 *
 * catch:
 * - Optional.
 * - Can have multiple catch blocks.
 *
 * finally:
 * - Optional.
 * - Used for cleanup activities.
 *
 * Common Use Cases:
 *
 * - Closing DB Connections
 * - Closing Files
 * - Releasing Resources
 *
 * 4. Interview Questions
 *
 * Q1: What is the purpose of try block?
 *
 * Answer:
 *
 * Contains code that may throw exception.
 *
 * Q2: What is the purpose of catch block?
 *
 * Answer:
 *
 * Handles exceptions.
 *
 * Q3: What is finally block?
 *
 * Answer:
 *
 * Cleanup block that executes regardless
 * of exception occurrence.
 *
 * Q4: Can try exist without catch?
 *
 * Answer:
 *
 * Yes.
 *
 * try + finally is valid.
 *
 * Q5: Can finally exist without catch?
 *
 * Answer:
 *
 * Yes.
 *
 * Q6: Will finally execute if exception occurs?
 *
 * Answer:
 *
 * Yes.
 *
 * Q7: Will finally execute if return statement exists?
 *
 * Answer:
 *
 * Yes.
 *
 * Q8: When will finally not execute?
 *
 * Answer:
 *
 * System.exit()
 * JVM Crash
 * Power Failure
 *
 * 5. Internal Working
 *
 * Scenario 1:
 *
 * try
 *   |
 * No Exception
 *   |
 * finally
 *
 * Scenario 2:
 *
 * try
 *   |
 * Exception
 *   |
 * catch
 *   |
 * finally
 *
 * 6. Memory Representation
 *
 * Stack Memory
 * -----------------------------------
 *
 * main()
 *   |
 * try block
 *   |
 * Exception Object
 *   |
 * catch block
 *   |
 * finally block
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * try/catch handling -> O(1)
 *
 * Actual cost depends on exception creation
 * and stack trace generation.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * finally executes only when exception occurs.
 *
 * False.
 *
 * Trap 2:
 * finally is mandatory.
 *
 * False.
 *
 * Trap 3:
 * catch block is mandatory.
 *
 * False.
 *
 * Trap 4:
 * finally never executes after return.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - try
 * - catch
 * - finally
 * - ArithmeticException
 *
 * 10. Output
 *
 * Inside Try Block
 *
 * Exception Handled :
 * / by zero
 *
 * Finally Block Executed
 *
 * =========================================================
 */
public class TryCatchFinallyExample {

    public static void main(String[] args) {

        try {

            System.out.println("Inside Try Block");

            int result = 10 / 0;

            System.out.println(result);



        } catch (ArithmeticException exception) {

            System.out.println(
                    "\nException Handled :");

            System.out.println(
                    exception.getMessage());

        } finally {

            System.out.println(
                    "\nFinally Block Executed");
        }

        try {
            String str=null;
            if (str.equalsIgnoreCase("1")){
                System.out.println("equals");
            }
        } catch (Exception e) {
            System.out.println("exception occur "+e.getClass().getSimpleName());
            throw new RuntimeException(e);
        }finally {
            System.exit(1);
            System.out.println("finally execute");
        }
    }
}