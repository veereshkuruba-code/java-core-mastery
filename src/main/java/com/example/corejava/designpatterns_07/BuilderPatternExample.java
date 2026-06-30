package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.Employee;

/**
 * =========================================================
 * Topic: Builder Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Builder Pattern is a Creational Design Pattern
 * used to construct complex objects step by step.
 *
 * It is useful when an object contains many fields
 * and constructors become difficult to manage.
 *
 * Instead of:
 *
 * new Employee(1, "Veeresh", 50000,
 *              "IT", "Bangalore")
 *
 * We use:
 *
 * Employee.builder()
 *         .id(1)
 *         .name("Veeresh")
 *         .build();
 *
 * 2. Real-world Example
 *
 * Consider ordering a Burger.
 *
 * Customer may choose:
 *
 * - Cheese
 * - Extra Patty
 * - Coke
 * - Fries
 *
 * Different combinations create
 * different products.
 *
 * Builder helps construct the final object.
 *
 * 3. Important Notes
 *
 * Category:
 *
 * Creational Design Pattern
 *
 * Advantages:
 *
 * - Readable code
 * - Flexible object creation
 * - Avoids telescoping constructors
 * - Immutable object creation
 *
 * Commonly Used In:
 *
 * - Lombok @Builder
 * - StringBuilder
 * - Spring Framework
 *
 * 4. Interview Questions
 *
 * Q1: What is Builder Pattern?
 *
 * Answer:
 *
 * A design pattern used to construct
 * complex objects step by step.
 *
 * Q2: Why Builder Pattern?
 *
 * Answer:
 *
 * To avoid constructor explosion.
 *
 * Q3: What problem does Builder solve?
 *
 * Answer:
 *
 * Telescoping Constructor Problem.
 *
 * Q4: Is Lombok @Builder based on
 * Builder Pattern?
 *
 * Answer:
 *
 * Yes.
 *
 * Q5: Name a JDK Builder example.
 *
 * Answer:
 *
 * StringBuilder
 *
 * 5. Internal Working
 *
 * Employee.builder()
 *      |
 *      +-- id(1)
 *      |
 *      +-- name("Veeresh")
 *      |
 *      +-- salary(50000)
 *      |
 *      +-- build()
 *      |
 *      v
 * Employee Object
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * EmployeeBuilder
 *        |
 *        +--- id
 *        +--- name
 *        +--- salary
 *        |
 *      build()
 *        |
 * Employee Object
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * Object Creation
 *
 * O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Builder Pattern improves performance.
 *
 * False.
 *
 * Main purpose is readability.
 *
 * Trap 2:
 * Builder Pattern replaces Factory Pattern.
 *
 * False.
 *
 * Both solve different problems.
 *
 * Trap 3:
 * Builder Pattern is only for immutable objects.
 *
 * False.
 *
 * Trap 4:
 * Builder Pattern is not used in Spring.
 *
 * False.
 *
 * Used heavily.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Builder Pattern
 * - Fluent API
 * - Readable Object Creation
 *
 * 10. Output
 *
 * Employee(id=1,
 *          name=Veeresh,
 *          salary=50000.0,
 *          department=IT)
 *
 * =========================================================
 */
public class BuilderPatternExample {

    public static void main(String[] args) {

        Employee employee =
                Employee.builder()
                        .id(1)
                        .name("Veeresh")
                        .department("IT")
                        .build();

        System.out.println(employee);
    }
}