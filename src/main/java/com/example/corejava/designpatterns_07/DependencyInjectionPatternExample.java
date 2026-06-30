package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.EmailService;
import com.example.corejava.designpatterns_07.helper.NotificationService;

/**
 * =========================================================
 * Topic: Dependency Injection Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Dependency Injection (DI) is a design pattern
 * in which dependencies are provided from outside
 * the class instead of creating them inside the class.
 *
 * Dependency:
 *
 * Object required by another object.
 *
 * Injection:
 *
 * Supplying dependency from outside.
 *
 * Category:
 *
 * Structural / Architectural Pattern
 *
 * 2. Real-world Example
 *
 * Notification System
 *
 * NotificationService
 *         |
 *         |
 * EmailService
 *
 * Instead of NotificationService creating
 * EmailService object internally,
 * EmailService is injected from outside.
 *
 * 3. Important Notes
 *
 * Benefits:
 *
 * - Loose Coupling
 * - Easy Testing
 * - Better Maintainability
 * - Follows SOLID Principles
 *
 * Types of Dependency Injection:
 *
 * 1. Constructor Injection
 * 2. Setter Injection
 * 3. Field Injection
 *
 * Spring Recommended:
 *
 * Constructor Injection
 *
 * 4. Interview Questions
 *
 * Q1: What is Dependency Injection?
 *
 * Answer:
 *
 * Providing dependencies from outside
 * the class.
 *
 * Q2: Why use Dependency Injection?
 *
 * Answer:
 *
 * To reduce tight coupling.
 *
 * Q3: Which injection type is preferred?
 *
 * Answer:
 *
 * Constructor Injection.
 *
 * Q4: Difference between DI and IoC?
 *
 * Answer:
 *
 * DI:
 * Technique.
 *
 * IoC:
 * Principle.
 *
 * DI is one way to achieve IoC.
 *
 * Q5: How does Spring implement DI?
 *
 * Answer:
 *
 * Using IoC Container.
 *
 * 5. Internal Working
 *
 * Without DI
 *
 * NotificationService
 *        |
 * new EmailService()
 *
 * Tight Coupling
 *
 * -----------------------------------
 *
 * With DI
 *
 * EmailService
 *       |
 * Injected
 *       |
 * NotificationService
 *
 * Loose Coupling
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 *
 * EmailService
 *       |
 *       |
 * NotificationService
 *
 * Reference Injected
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Dependency Lookup
 *
 * O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * DI and IoC are same.
 *
 * False.
 *
 * Trap 2:
 * Spring uses only Field Injection.
 *
 * False.
 *
 * Trap 3:
 * DI creates tight coupling.
 *
 * False.
 *
 * Trap 4:
 * Constructor Injection is outdated.
 *
 * False.
 *
 * Recommended approach.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Dependency Injection
 * - Constructor Injection
 * - Loose Coupling
 *
 * 10. Output
 *
 * Email Notification Sent
 *
 * =========================================================
 */
public class DependencyInjectionPatternExample {

    public static void main(String[] args) {

        EmailService emailService =
                new EmailService();

        NotificationService notificationService =
                new NotificationService(
                        emailService
                );

        notificationService.sendNotification();
    }
}