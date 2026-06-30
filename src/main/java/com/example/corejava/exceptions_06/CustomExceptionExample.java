package com.example.corejava.exceptions_06;

import com.example.corejava.exceptions_06.helper.InvalidAgeException;

/**
 * =========================================================
 * Topic: Custom Exception Example
 * =========================================================
 *
 * 1. Definition
 *
 * Java allows developers to create their own
 * exception classes.
 *
 * These are called Custom Exceptions or
 * User Defined Exceptions.
 *
 * Custom Exceptions are useful when built-in
 * exceptions do not clearly represent a
 * business rule violation.
 *
 * 2. Real-world Example
 *
 * Banking Application
 *
 * Rule:
 *
 * Minimum age must be 18 years.
 *
 * Instead of throwing:
 *
 * IllegalArgumentException
 *
 * We can create:
 *
 * InvalidAgeException
 *
 * which clearly represents the business rule.
 *
 * 3. Important Notes
 *
 * Types of Custom Exceptions:
 *
 * 1. Checked Custom Exception
 *
 * extends Exception
 *
 * 2. Unchecked Custom Exception
 *
 * extends RuntimeException
 *
 * Use Checked Exception:
 *
 * When caller must handle exception.
 *
 * Use RuntimeException:
 *
 * For programming/business validation errors.
 *
 * 4. Interview Questions
 *
 * Q1: What is a Custom Exception?
 *
 * Answer:
 *
 * User-defined exception created by extending
 * Exception or RuntimeException.
 *
 * Q2: Why create Custom Exceptions?
 *
 * Answer:
 *
 * Better readability and business-specific
 * error handling.
 *
 * Q3: Difference between extending Exception
 * and RuntimeException?
 *
 * Answer:
 *
 * Exception:
 * Checked Exception
 *
 * RuntimeException:
 * Unchecked Exception
 *
 * Q4: Which is preferred?
 *
 * Answer:
 *
 * Depends on requirement.
 *
 * Most business validations generally use
 * RuntimeException.
 *
 * Q5: Can Custom Exception have constructors?
 *
 * Answer:
 *
 * Yes.
 *
 * 5. Internal Working
 *
 * validateAge()
 *        |
 *        v
 * Age < 18 ?
 *        |
 *       Yes
 *        |
 * throw InvalidAgeException
 *        |
 * catch block
 *
 * 6. Memory Representation
 *
 * Stack Memory
 * -----------------------------------
 *
 * main()
 *   |
 * validateAge()
 *   |
 * InvalidAgeException Object
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Exception Creation -> O(1)
 *
 * Exception Handling -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Custom Exceptions must extend Exception.
 *
 * False.
 *
 * Can extend RuntimeException also.
 *
 * Trap 2:
 * Custom Exceptions cannot have constructors.
 *
 * False.
 *
 * Trap 3:
 * Custom Exceptions are only for checked
 * exceptions.
 *
 * False.
 *
 * Trap 4:
 * Business rules should always use
 * built-in exceptions.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Custom Exception
 * - Business Validation
 * - Exception Handling
 *
 * 10. Output
 *
 * Exception Caught :
 * Age must be 18 or above
 *
 * =========================================================
 */
public class CustomExceptionExample {

    public static void main(String[] args) {

        try {

            validateAge(16);

        } catch (InvalidAgeException exception) {

            System.out.println(
                    "Exception Caught :");

            System.out.println(
                    exception.getMessage());
        }
    }

    private static void validateAge(int age)
            throws InvalidAgeException {

        if (age < 18) {

            throw new InvalidAgeException(
                    "Age must be 18 or above");
        }

        System.out.println(
                "Eligible for Registration");
    }
}