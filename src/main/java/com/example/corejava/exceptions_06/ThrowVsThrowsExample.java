package com.example.corejava.exceptions_06;

/**
 * =========================================================
 * Topic: Throw Vs Throws Example
 * =========================================================
 *
 * 1. Definition
 *
 * throw:
 * Used to explicitly throw an exception.
 *
 * throws:
 * Used to declare exceptions that may be thrown
 * by a method.
 *
 * Many developers confuse these two keywords,
 * making this a very common interview question.
 *
 * 2. Real-world Example
 *
 * Consider an ATM System.
 *
 * If balance is insufficient:
 *
 * throw:
 * Explicitly throw exception.
 *
 * Method declaration:
 *
 * throws:
 * Inform caller that exception may occur.
 *
 * 3. Important Notes
 *
 * throw:
 *
 * - Keyword
 * - Used inside method body
 * - Throws one exception object
 * - Followed by exception instance
 *
 * Example:
 *
 * throw new RuntimeException("Error");
 *
 * -----------------------------------
 *
 * throws:
 *
 * - Keyword
 * - Used in method signature
 * - Declares possible exceptions
 * - Can declare multiple exceptions
 *
 * Example:
 *
 * public void readFile()
 *      throws IOException
 *
 * 4. Interview Questions
 *
 * Q1: Difference between throw and throws?
 *
 * Answer:
 *
 * throw:
 * - Explicitly throws exception
 * - Used inside method
 *
 * throws:
 * - Declares exception
 * - Used in method signature
 *
 * Q2: Can throw be used for checked exceptions?
 *
 * Answer:
 *
 * Yes.
 *
 * Q3: Can throws declare multiple exceptions?
 *
 * Answer:
 *
 * Yes.
 *
 * Example:
 *
 * throws IOException, SQLException
 *
 * Q4: Is throw followed by class name or object?
 *
 * Answer:
 *
 * Exception Object.
 *
 * Example:
 *
 * throw new RuntimeException();
 *
 * Q5: Is throws mandatory for RuntimeException?
 *
 * Answer:
 *
 * No.
 *
 * RuntimeExceptions are unchecked.
 *
 * 5. Internal Working
 *
 * Method Call
 *      |
 *      v
 * throw Exception
 *      |
 *      v
 * Exception Object Created
 *      |
 *      v
 * JVM Searches Handler
 *
 * -----------------------------------
 *
 * Method Declaration
 *      |
 * throws Exception
 *      |
 * Caller Must Handle
 *
 * 6. Memory Representation
 *
 * Stack Memory
 * ------------------------------------
 *
 * main()
 *      |
 * validateAge()
 *      |
 * Exception Object
 *      |
 * Exception Propagation
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * throw     -> O(1)
 * throws    -> O(1)
 *
 * Stack trace creation may add overhead.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * throw and throws are same.
 *
 * False.
 *
 * Trap 2:
 * throw can throw multiple exceptions.
 *
 * False.
 *
 * One exception at a time.
 *
 * Trap 3:
 * throws actually throws exception.
 *
 * False.
 *
 * It only declares.
 *
 * Trap 4:
 * RuntimeException requires throws.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - throw
 * - throws
 * - Custom validation
 *
 * 10. Output
 *
 * Exception Caught :
 * Age cannot be less than 18
 *
 * =========================================================
 */
public class ThrowVsThrowsExample {

    public static void main(String[] args) {

        try {

            validateAge(19);
            validateAge2(20);

        } catch (Exception exception) {

            System.out.println(
                    "Exception Caught :");

            System.out.println(
                    exception.getMessage());
        }
    }

    public static void validateAge(int age)
            throws Exception {

        if (age < 18) {

            throw new Exception(
                    "Age cannot be less than 18"
            );
        }

        System.out.println(
                "Eligible for Voting");
    }

  static void  validateAge2(int age) throws Exception {

            if (age > 18) {

                throw new NullPointerException("age less than 18");
            }
            else if (age<30){
                throw new Exception("runtimw");
            }

    }
}