package com.example.corejava.exceptions_06;

import java.io.BufferedReader;
import java.io.StringReader;

/**
 * =========================================================
 * Topic: Try-With-Resources Example
 * =========================================================
 *
 * 1. Definition
 *
 * Try-With-Resources was introduced in Java 7.
 *
 * It automatically closes resources after use.
 *
 * Resources used inside try() must implement:
 *
 * AutoCloseable
 *
 * This eliminates the need for explicit
 * resource cleanup in finally blocks.
 *
 * 2. Real-world Example
 *
 * Reading a file.
 *
 * Before Java 7:
 *
 * Open File
 *      |
 * Read File
 *      |
 * finally
 *      |
 * Close File
 *
 * After Java 7:
 *
 * try(resource)
 *      |
 * Resource Automatically Closed
 *
 * 3. Important Notes
 *
 * - Introduced in Java 7.
 * - Automatically closes resources.
 * - Reduces boilerplate code.
 * - Prevents resource leaks.
 * - Resource must implement AutoCloseable.
 *
 * Common Resources:
 *
 * FileInputStream
 * BufferedReader
 * Connection
 * PreparedStatement
 * ResultSet
 * Scanner
 *
 * 4. Interview Questions
 *
 * Q1: What is Try-With-Resources?
 *
 * Answer:
 *
 * A mechanism that automatically closes
 * resources after use.
 *
 * Q2: Which interface is required?
 *
 * Answer:
 *
 * AutoCloseable
 *
 * Q3: Why was Try-With-Resources introduced?
 *
 * Answer:
 *
 * To avoid resource leaks and reduce
 * finally block cleanup code.
 *
 * Q4: Is finally required with
 * Try-With-Resources?
 *
 * Answer:
 *
 * No.
 *
 * Resource cleanup is automatic.
 *
 * Q5: Which executes first?
 *
 * Answer:
 *
 * Resource close()
 *      ↓
 * finally block
 *
 * 5. Internal Working
 *
 * try(resource)
 *      |
 * Business Logic
 *      |
 * close()
 * (Automatic)
 *      |
 * finally
 *
 * Compiler internally generates cleanup code.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * BufferedReader
 *      |
 * Open Resource
 *      |
 * Auto Close
 *
 * ------------------------------------
 *
 * Resource released automatically.
 *
 * 7. Time Complexity
 *
 * Resource Open     -> O(1)
 * Resource Close    -> O(1)
 *
 * Depends on actual implementation.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Try-With-Resources removes exceptions.
 *
 * False.
 *
 * Trap 2:
 * Any object can be used as resource.
 *
 * False.
 *
 * Must implement AutoCloseable.
 *
 * Trap 3:
 * finally block is mandatory.
 *
 * False.
 *
 * Trap 4:
 * Resources remain open after try block.
 *
 * False.
 *
 * Resources are automatically closed.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Try-With-Resources
 * - Automatic Resource Closing
 * - BufferedReader Usage
 *
 * 10. Output
 *
 * Java
 * Spring Boot
 * Docker
 *
 * Resource Closed Automatically
 *
 * =========================================================
 */
public class TryWithResourcesExample {

    public static void main(String[] args) {

        String data =
                """
                Java
                Spring Boot
                Docker
                """;

        try (BufferedReader reader =
                     new BufferedReader(
                             new StringReader(data))) {

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

        } catch (Exception exception) {

            System.out.println(
                    exception.getMessage());
        }

        System.out.println(
                "\nResource Closed Automatically");
    }
}