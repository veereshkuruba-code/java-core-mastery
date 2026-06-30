package com.example.corejava.solid_09;

import com.example.corejava.solid_09.helper.Chef;
import com.example.corejava.solid_09.helper.Developer;

/**
 * =========================================================
 * Topic: Interface Segregation Principle (ISP)
 * =========================================================
 *
 * 1. Definition
 *
 * Clients should not be forced to depend
 * on methods they do not use.
 *
 * Large interfaces should be split into
 * smaller focused interfaces.
 *
 * 2. Real-world Example
 *
 * Imagine:
 *
 * Worker Interface
 *
 * - code()
 * - cook()
 *
 * Developer can code.
 * Chef can cook.
 *
 * Problem:
 *
 * Developer is forced to implement cook().
 *
 * Chef is forced to implement code().
 *
 * ISP Violation.
 *
 * 3. Important Notes
 *
 * Bad:
 *
 * One huge interface.
 *
 * Good:
 *
 * Multiple focused interfaces.
 *
 * Benefits:
 *
 * - Loose Coupling
 * - Better Maintainability
 * - Easier Testing
 * - Cleaner Design
 *
 * 4. Interview Questions
 *
 * Q1: What is ISP?
 *
 * Answer:
 *
 * No class should be forced to implement
 * methods it doesn't need.
 *
 * Q2: Why is ISP important?
 *
 * Answer:
 *
 * Prevents fat interfaces.
 *
 * Q3: How to achieve ISP?
 *
 * Answer:
 *
 * Split large interfaces into smaller ones.
 *
 * Q4: Real Spring Boot example?
 *
 * Answer:
 *
 * Spring Data Repository Interfaces.
 *
 * 5. Internal Working
 *
 * CodingWorker
 *       |
 * Developer
 *
 * CookingWorker
 *       |
 * Chef
 *
 * 6. Memory Representation
 *
 * Heap
 * -----------------------------------
 *
 * Developer
 *       |
 * CodingWorker
 *
 * Chef
 *       |
 * CookingWorker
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
 * Bigger interfaces are better.
 *
 * False.
 *
 * Trap 2:
 * One interface should contain all methods.
 *
 * False.
 *
 * Trap 3:
 * ISP removes interfaces.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Interface Segregation
 * - Small Focused Interfaces
 *
 * 10. Output
 *
 * Writing Java Code
 *
 * Cooking Food
 *
 * =========================================================
 */
public class InterfaceSegregationPrincipleExample {

    public static void main(String[] args) {

        Developer developer =
                new Developer();

        developer.code();

        Chef chef =
                new Chef();

        chef.cook();
    }
}