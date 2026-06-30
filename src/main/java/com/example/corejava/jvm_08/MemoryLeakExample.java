package com.example.corejava.jvm_08;

import java.util.ArrayList;
import java.util.List;

/**
 * =========================================================
 * Topic: Memory Leak Example
 * =========================================================
 *
 * 1. Definition
 *
 * Memory Leak occurs when objects are no longer
 * needed by the application but are still
 * reachable through references.
 *
 * Since references exist, Garbage Collector
 * cannot reclaim memory.
 *
 * Result:
 *
 * Heap Memory keeps growing.
 *
 * Eventually:
 *
 * OutOfMemoryError
 *
 * 2. Real-world Example
 *
 * Cache Implementation
 *
 * User Data Stored
 *       |
 * Never Removed
 *       |
 * Heap Usage Grows
 *       |
 * Memory Leak
 *
 * 3. Important Notes
 *
 * Java has Garbage Collection.
 *
 * But memory leaks can still happen.
 *
 * Reason:
 *
 * GC removes only unreachable objects.
 *
 * Reachable Objects:
 *
 * NOT eligible for GC.
 *
 * Common Causes:
 *
 * 1. Static Collections
 * 2. Unclosed Resources
 * 3. Listener Registrations
 * 4. Large Caches
 * 5. ThreadLocal Misuse
 *
 * 4. Interview Questions
 *
 * Q1: Can Java have Memory Leaks?
 *
 * Answer:
 *
 * Yes.
 *
 * Q2: If GC exists, why Memory Leaks occur?
 *
 * Answer:
 *
 * Objects remain reachable.
 *
 * GC cannot remove reachable objects.
 *
 * Q3: Most common cause?
 *
 * Answer:
 *
 * Static Collections.
 *
 * Q4: Which error may occur?
 *
 * Answer:
 *
 * OutOfMemoryError
 *
 * Q5: How to prevent Memory Leaks?
 *
 * Answer:
 *
 * Remove unused references.
 * Close resources.
 * Clear collections.
 *
 * 5. Internal Working
 *
 * Static List
 *      |
 * Employee Objects Added
 *      |
 * References Remain
 *      |
 * GC Cannot Remove
 *      |
 * Heap Usage Increases
 *
 * 6. Memory Representation
 *
 * Heap
 * ------------------------------------
 *
 * Employee-1
 * Employee-2
 * Employee-3
 * Employee-4
 *
 * ------------------------------------
 *
 * Static List
 *      |
 * References To All Objects
 *
 * GC Cannot Reclaim
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * Add To List
 *
 * O(1)
 *
 * Memory Consumption
 *
 * O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Java cannot have memory leaks.
 *
 * False.
 *
 * Trap 2:
 * GC removes all objects.
 *
 * False.
 *
 * Trap 3:
 * Static collections are always safe.
 *
 * False.
 *
 * Trap 4:
 * Reachable objects can be collected.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Memory Leak
 * - Static Collection Reference
 *
 * 10. Output
 *
 * Objects Added : 100000
 *
 * Memory Leak Simulation Complete
 *
 * =========================================================
 */
public class MemoryLeakExample {

    private static final List<Employee> EMPLOYEES =
            new ArrayList<>();

    public static void main(String[] args) {

        for (int i = 1; i <= 1000; i++) {

            EMPLOYEES.add(
                    new Employee(
                            i,
                            "Employee-" + i
                    )
            );
        }

        System.out.println(
                "Objects Added : "
                        + EMPLOYEES.size());

        System.out.println(
                "\nMemory Leak Simulation Complete");
    }

    static class Employee {

        private Integer id;

        private String name;

        public Employee(
                Integer id,
                String name) {

            this.id = id;
            this.name = name;
        }
    }
}