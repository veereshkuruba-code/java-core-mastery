package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.BasicCoffee;
import com.example.corejava.designpatterns_07.helper.Coffee;
import com.example.corejava.designpatterns_07.helper.MilkDecorator;
import com.example.corejava.designpatterns_07.helper.SugarDecorator;

/**
 * =========================================================
 * Topic: Decorator Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Decorator Pattern is a Structural Design Pattern.
 *
 * It allows adding new behavior to an object
 * dynamically without modifying its existing code.
 *
 * Instead of changing the original class,
 * functionality is added by wrapping the object.
 *
 * Category:
 *
 * Structural Design Pattern
 *
 * 2. Real-world Example
 *
 * Coffee Shop
 *
 * Basic Coffee
 *      |
 * Add Milk
 *      |
 * Add Sugar
 *      |
 * Final Coffee
 *
 * Each decorator adds additional behavior.
 *
 * 3. Important Notes
 *
 * Components:
 *
 * Component
 * Concrete Component
 * Decorator
 * Concrete Decorator
 *
 * Advantages:
 *
 * - Open Closed Principle
 * - Runtime Behavior Addition
 * - Avoids Large Inheritance Hierarchy
 *
 * 4. Interview Questions
 *
 * Q1: What is Decorator Pattern?
 *
 * Answer:
 *
 * Pattern used to add functionality
 * dynamically to an object.
 *
 * Q2: Why use Decorator Pattern?
 *
 * Answer:
 *
 * To avoid creating multiple subclasses.
 *
 * Q3: Difference between Decorator
 * and Inheritance?
 *
 * Answer:
 *
 * Decorator:
 * Runtime behavior addition.
 *
 * Inheritance:
 * Compile-time behavior addition.
 *
 * Q4: Real-world JDK example?
 *
 * Answer:
 *
 * BufferedInputStream
 * BufferedReader
 * DataInputStream
 *
 * Q5: Which SOLID principle does it support?
 *
 * Answer:
 *
 * Open Closed Principle.
 *
 * 5. Internal Working
 *
 * BasicCoffee
 *      |
 * MilkDecorator
 *      |
 * SugarDecorator
 *      |
 * Final Output
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 *
 * SugarDecorator
 *        |
 * MilkDecorator
 *        |
 * BasicCoffee
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Operation Execution
 *
 * O(n)
 *
 * n = Number of Decorators
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Decorator modifies original class.
 *
 * False.
 *
 * Trap 2:
 * Decorator and Adapter are same.
 *
 * False.
 *
 * Trap 3:
 * Decorator uses inheritance only.
 *
 * False.
 *
 * Trap 4:
 * Behavior cannot be added at runtime.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Decorator Pattern
 * - Runtime Behavior Addition
 * - Object Wrapping
 *
 * 10. Output
 *
 * Basic Coffee + Milk + Sugar
 *
 * =========================================================
 */
public class DecoratorPatternExample {

    public static void main(String[] args) {

        Coffee coffee =
                new SugarDecorator(
                        new MilkDecorator(
                                new BasicCoffee()
                        )
                );

        System.out.println(
                coffee.getDescription()
        );
    }
}