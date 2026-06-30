package com.example.corejava.oops_01;

/**
 * =========================================================
 * Topic: Checked vs Unchecked Exception
 * =========================================================
 *
 * 1. Definition
 *
 * Checked Exception:
 * Exceptions checked at compile time.
 *
 * Unchecked Exception:
 * Exceptions checked at runtime.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Checked Exception:
 * File handling where compiler forces handling.
 *
 * Unchecked Exception:
 * Dividing by zero or null access during runtime.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Checked Exception:
 * 1. Checked during compilation.
 * 2. Must handle using try-catch
 *    or throws keyword.
 * 3. Child of Exception class.
 *
 * Examples:
 * - IOException
 * - SQLException
 *
 * Unchecked Exception:
 * 1. Occurs at runtime.
 * 2. Handling optional.
 * 3. Child of RuntimeException.
 *
 * Examples:
 * - NullPointerException
 * - ArithmeticException
 * - ArrayIndexOutOfBoundsException
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between checked and
 * unchecked exception?
 *
 * Checked Exception:
 * - Compile-time checking
 * - Mandatory handling
 *
 * Unchecked Exception:
 * - Runtime checking
 * - Optional handling
 *
 * Q2. Example of checked exception?
 * Answer:
 * IOException
 *
 * Q3. Example of unchecked exception?
 * Answer:
 * NullPointerException
 *
 * Q4. Which keyword used to throw exception?
 * Answer:
 * throw
 *
 * Q5. Which keyword used to declare exception?
 * Answer:
 * throws
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * Checked Exception:
 * FileReader may throw FileNotFoundException.
 *
 * Unchecked Exception:
 * Division by zero causes ArithmeticException.
 *
 * =========================================================
 *
 * 6. Output
 *
 * Checked Exception handled
 *
 * Unchecked Exception handled:
 * / by zero
 *
 * =========================================================
 */

import java.io.FileReader;
import java.io.FileNotFoundException;

public class CheckedVsUncheckedException {

    public static void main(String[] args) {

        // Checked Exception
        try {

            FileReader fileReader =
                    new FileReader("sample.txt");

        } catch (FileNotFoundException e) {

            System.out.println(
                    "Checked Exception handled"
            );
        }

        System.out.println();

        // Unchecked Exception
        try {

            int result = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println(
                    "Unchecked Exception handled: "
                            + e.getMessage()
            );
        }
    }
}