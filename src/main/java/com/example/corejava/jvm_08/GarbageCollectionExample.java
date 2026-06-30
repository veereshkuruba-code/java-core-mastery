package com.example.corejava.jvm_08;

/**
 * =========================================================
 * Topic: Garbage Collection Example
 * =========================================================
 *
 * 1. Definition
 *
 * Garbage Collection (GC) is a JVM mechanism
 * that automatically removes unused objects
 * from Heap Memory.
 *
 * Purpose:
 *
 * Reclaim memory occupied by unreachable objects.
 *
 *
 * Java developers do not manually free memory.
 *
 * JVM handles it automatically.
 *
 * 2. Real-world Example
 *
 * Employee employee =
 *      new Employee();
 *
 * employee = null;
 *
 * Now object has no reference.
 *
 * Object becomes eligible for GC.
 *
 * JVM may remove it later.
 *
 * 3. Important Notes
 *
 * Garbage Collector works only on:
 *
 * Heap Memory
 *
 * Not on:
 *
 * - Stack
 * - Method Area
 *
 * Object becomes eligible for GC when:
 *
 * 1. Reference becomes null
 * 2. Reassigned reference
 * 3. Anonymous object
 * 4. Island of Isolation
 *
 * Important:
 *
 * Eligible for GC
 * !=
 * Immediately Removed
 *
 * JVM decides when to run GC.
 *
 * 4. Interview Questions
 *
 * Q1: What is Garbage Collection?
 *
 * Answer:
 *
 * Automatic memory cleanup mechanism.
 *
 * Q2: Which memory is cleaned by GC?
 *
 * Answer:
 *
 * Heap Memory.
 *
 * Q3: Can we force Garbage Collection?
 *
 * Answer:
 *
 * No.
 *
 * We can only request:
 *
 * System.gc();
 *
 * JVM may ignore it.
 *
 * Q4: What is an eligible object?
 *
 * Answer:
 *
 * Object having no reachable reference.
 *
 * Q5: Does GC destroy objects immediately?
 *
 * Answer:
 *
 * No.
 *
 * JVM decides.
 *
 * Q6: Is finalize() guaranteed?
 *
 * Answer:
 *
 * No.
 *
 * Deprecated since Java 9.
 *
 * 5. Internal Working
 *
 * Heap
 *
 * Employee Object
 *      |
 * Reference Lost
 *      |
 * Eligible For GC
 *      |
 * GC Marks Object
 *      |
 * Memory Reclaimed
 *
 * 6. Memory Representation
 *
 * Before GC
 *
 * Stack
 * ----------------------
 * employee ----+
 *
 * Heap
 * ----------------------
 * Employee Object
 *
 * ----------------------
 *
 * After:
 *
 * employee = null;
 *
 * Stack
 * ----------------------
 * employee -> null
 *
 * Heap
 * ----------------------
 * Employee Object
 *
 * Eligible For GC
 *
 * ----------------------
 *
 * 7. Time Complexity
 *
 * Depends on:
 *
 * - Heap Size
 * - GC Algorithm
 * - Live Objects
 *
 * Not fixed.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * System.gc() guarantees GC.
 *
 * False.
 *
 * Trap 2:
 * GC cleans Stack.
 *
 * False.
 *
 * Trap 3:
 * Null object is immediately removed.
 *
 * False.
 *
 * Trap 4:
 * finalize() is recommended.
 *
 * False.
 *
 * Deprecated.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Object Eligibility
 * - System.gc()
 *
 * 10. Output
 *
 * Employee Created
 *
 * Employee Eligible For GC
 *
 * GC Requested
 *
 * =========================================================
 */
public class GarbageCollectionExample {

    public static void main(String[] args) {

        Employee employee =
                new Employee(
                        1,
                        "Veeresh"
                );

        System.out.println(
                "Employee Created");

        employee = null;

        System.out.println(
                "\nEmployee Eligible For GC");

        System.gc();

        System.out.println(
                "\nGC Requested");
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