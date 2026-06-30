package com.example.corejava.solid_09;

import com.example.corejava.solid_09.helper.EmailNotificationService;
import com.example.corejava.solid_09.helper.NotificationService;
import com.example.corejava.solid_09.helper.UserServiceTwo;

/**
 * =========================================================
 * Topic: Dependency Inversion Principle (DIP)
 * =========================================================
 *
 * 1. Definition
 *
 * High-level modules should not depend
 * on low-level modules.
 *
 * Both should depend on abstractions.
 *
 * Abstractions should not depend on details.
 *
 * Details should depend on abstractions.
 *
 * 2. Real-world Example
 *
 * User Registration System
 *
 * UserService
 *      |
 * NotificationService
 *      |
 * EmailNotificationService
 *
 * UserService should depend on
 * NotificationService interface,
 * not EmailNotificationService class.
 *
 * 3. Important Notes
 *
 * High-Level Module:
 *
 * Business Logic
 *
 * Example:
 *
 * UserService
 *
 * ----------------------------
 *
 * Low-Level Module:
 *
 * Implementation Details
 *
 * Example:
 *
 * EmailNotificationService
 *
 * SmsNotificationService
 *
 * ----------------------------
 *
 * Both depend on:
 *
 * NotificationService Interface
 *
 * 4. Interview Questions
 *
 * Q1: What is DIP?
 *
 * Answer:
 *
 * Depend on abstractions,
 * not concrete implementations.
 *
 * Q2: Why is DIP important?
 *
 * Answer:
 *
 * Reduces tight coupling.
 *
 * Q3: How does Spring implement DIP?
 *
 * Answer:
 *
 * Through Dependency Injection.
 *
 * Q4: Difference between DI and DIP?
 *
 * Answer:
 *
 * DIP = Principle
 *
 * DI = Technique
 *
 * DI helps implement DIP.
 *
 * 5. Internal Working
 *
 * UserService
 *      |
 * NotificationService
 *      |
 * -----------------------
 * |                     |
 * Email             SMS
 *
 * 6. Memory Representation
 *
 * Heap
 * -----------------------------------
 *
 * UserService
 *      |
 * NotificationService
 *
 *      |
 * EmailNotificationService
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
 * DIP and DI are same.
 *
 * False.
 *
 * Trap 2:
 * High-level modules should depend
 * on concrete classes.
 *
 * False.
 *
 * Trap 3:
 * Interfaces are unnecessary.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Dependency Inversion
 * - Loose Coupling
 *
 * 10. Output
 *
 * Sending Email Notification
 *
 * =========================================================
 */
public class DependencyInversionPrincipleExample {

    public static void main(String[] args) {

        NotificationService notificationService =
                new EmailNotificationService();

        UserServiceTwo userService =
                new UserServiceTwo(
                        notificationService
                );

        userService.registerUser();
    }
}