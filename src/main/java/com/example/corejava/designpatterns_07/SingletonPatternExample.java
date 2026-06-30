package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.Singleton;

/**
 * =========================================================
 * Topic: Singleton Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Singleton Pattern ensures that only one
 * object of a class is created throughout
 * the application lifecycle.
 *
 * It provides a global access point to
 * that object.
 *
 * Category:
 *
 * Creational Design Pattern
 *
 * 2. Real-world Example
 *
 * Consider a Database Connection Manager.
 *
 * Creating multiple connection manager objects
 * is unnecessary and wasteful.
 *
 * One shared instance is sufficient.
 *
 * Examples:
 *
 * - Logger
 * - Configuration Manager
 * - Cache Manager
 * - Database Connection Manager
 * - Runtime Class
 *
 * 3. Important Notes
 *
 * Characteristics:
 *
 * - Only one instance
 * - Global access point
 * - Lazy or Eager initialization
 *
 * Steps:
 *
 * 1. Private Constructor
 * 2. Static Instance Variable
 * 3. Public Static Getter Method
 *
 * Types:
 *
 * - Eager Singleton
 * - Lazy Singleton
 * - Thread Safe Singleton
 * - Bill Pugh Singleton
 * - Enum Singleton
 *
 * 4. Interview Questions
 *
 * Q1: What is Singleton Pattern?
 *
 * Answer:
 *
 * A design pattern that allows only one
 * instance of a class.
 *
 * Q2: Why private constructor?
 *
 * Answer:
 *
 * Prevents object creation using new keyword.
 *
 * Q3: Is Singleton thread-safe?
 *
 * Answer:
 *
 * Depends on implementation.
 *
 * Q4: Best Singleton implementation?
 *
 * Answer:
 *
 * Bill Pugh Singleton
 *
 * or
 *
 * Enum Singleton
 *
 * Q5: Can Singleton be broken?
 *
 * Answer:
 *
 * Yes.
 *
 * Using:
 *
 * - Reflection
 * - Serialization
 * - Cloning
 *
 * 5. Internal Working
 *
 * getInstance()
 *       |
 * instance == null ?
 *       |
 *      Yes
 *       |
 * Create Object
 *       |
 * Return Object
 *
 * Future Calls
 *       |
 * Return Same Object
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * Singleton Instance
 *
 * address -> 0x100
 *
 * obj1 ----------|
 * obj2 ----------|
 * obj3 ----------|
 *
 * All references point to same object
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * getInstance()
 *
 * O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Singleton means one object per thread.
 *
 * False.
 *
 * One object per JVM.
 *
 * Trap 2:
 * Constructor should be public.
 *
 * False.
 *
 * Must be private.
 *
 * Trap 3:
 * Singleton is always thread-safe.
 *
 * False.
 *
 * Depends on implementation.
 *
 * Trap 4:
 * Multiple getInstance() calls create
 * multiple objects.
 *
 * False.
 *
 * Same object is returned.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Singleton Pattern
 * - Single Instance Verification
 *
 * 10. Output
 *
 * Same Object ? true
 *
 * =========================================================
 */
public class SingletonPatternExample {

    public static void main(String[] args) {

        Singleton singleton1 =
                Singleton.getInstance();

        Singleton singleton2 =
                Singleton.getInstance();

        System.out.println(
                "Same Object ? "
                        + (singleton1 == singleton2));
    }
}