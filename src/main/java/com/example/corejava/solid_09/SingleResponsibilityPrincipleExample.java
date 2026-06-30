package com.example.corejava.solid_09;

import com.example.corejava.solid_09.helper.EmailService;
import com.example.corejava.solid_09.helper.UserRepository;
import com.example.corejava.solid_09.helper.UserService;

/**
 * =========================================================
 * Topic: Single Responsibility Principle (SRP)
 * =========================================================
 *
 * 1. Definition
 *
 * A class should have only one reason to change.
 *
 * One Class
 * One Responsibility
 *
 * SRP is the first principle of SOLID.
 *
 * 2. Real-world Example
 *
 * User Management System
 *
 * Responsibilities:
 *
 * - Save User
 * - Send Email
 * - Generate Report
 *
 * Bad Design:
 *
 * UserService does everything.
 *
 * Good Design:
 *
 * UserService -> Business Logic
 * UserRepository -> Database Logic
 * EmailService -> Email Logic
 *
 * 3. Important Notes
 *
 * Each class should have a single purpose.
 *
 * Benefits:
 *
 * - Easier Maintenance
 * - Better Testing
 * - Loose Coupling
 * - Cleaner Code
 *
 * 4. Interview Questions
 *
 * Q1: What is SRP?
 *
 * Answer:
 *
 * A class should have only one reason
 * to change.
 *
 * Q2: Why is SRP important?
 *
 * Answer:
 *
 * Improves maintainability and readability.
 *
 * Q3: How does Spring Boot follow SRP?
 *
 * Answer:
 *
 * Controller -> Request Handling
 * Service -> Business Logic
 * Repository -> Data Access
 *
 * 5. Internal Working
 *
 * Controller
 *      |
 * UserService
 *      |
 * UserRepository
 *
 * EmailService
 *
 * Separate Responsibilities
 *
 * 6. Memory Representation
 *
 * Heap
 * -----------------------------------
 *
 * UserService
 * UserRepository
 * EmailService
 *
 * Independent Responsibilities
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Not Applicable.
 *
 * Design Principle.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * One class can have multiple unrelated jobs.
 *
 * False.
 *
 * Trap 2:
 * Large classes are acceptable.
 *
 * False.
 *
 * Trap 3:
 * SRP means one method only.
 *
 * False.
 *
 * One responsibility, not one method.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - SRP
 * - Layer Separation
 *
 * 10. Output
 *
 * Saving User To Database
 *
 * Sending Welcome Email
 *
 * =========================================================
 */
public class SingleResponsibilityPrincipleExample {

    public static void main(String[] args) {

        UserRepository userRepository =
                new UserRepository();

        EmailService emailService =
                new EmailService();

        UserService userService =
                new UserService(
                        userRepository,
                        emailService
                );

        userService.registerUser(
                "Veeresh"
        );
    }
}