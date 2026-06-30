package com.example.corejava.jvm_08;

import java.util.ArrayList;
import java.util.List;

/**
 * =========================================================
 * Topic: OutOfMemoryError Example
 * =========================================================
 *
 * 1. Definition
 *
 * OutOfMemoryError (OOME) occurs when JVM
 * cannot allocate memory for new objects.
 *
 * It is a subclass of:
 *
 * Error
 *
 * Not Exception.
 *
 * JVM throws OutOfMemoryError when memory
 * resources are exhausted.
 *
 * 2. Real-world Example
 *
 * Application continuously creates objects.
 *
 * Heap becomes full.
 *
 * Garbage Collector cannot free enough memory.
 *
 * JVM throws:
 *
 * java.lang.OutOfMemoryError
 *
 * 3. Important Notes
 *
 * Common Types:
 *
 * 1. Java Heap Space
 * 2. Metaspace
 * 3. GC Overhead Limit Exceeded
 * 4. Direct Buffer Memory
 *
 * Most common:
 *
 * Java Heap Space
 *
 * Causes:
 *
 * - Memory Leaks
 * - Huge Collections
 * - Infinite Object Creation
 * - Large File Processing
 *
 * 4. Interview Questions
 *
 * Q1: What is OutOfMemoryError?
 *
 * Answer:
 *
 * JVM cannot allocate memory for new objects.
 *
 * Q2: Is OutOfMemoryError an Exception?
 *
 * Answer:
 *
 * No.
 *
 * It is an Error.
 *
 * Q3: Most common cause?
 *
 * Answer:
 *
 * Memory Leak
 *
 * Q4: Which memory area is usually involved?
 *
 * Answer:
 *
 * Heap Memory
 *
 * Q5: Can OutOfMemoryError be caught?
 *
 * Answer:
 *
 * Yes.
 *
 * But generally application recovery
 * is difficult.
 *
 * 5. Internal Working
 *
 * New Object Request
 *        |
 * Heap Full
 *        |
 * GC Triggered
 *        |
 * Memory Available?
 *        |
 *       No
 *        |
 * OutOfMemoryError
 *
 * 6. Memory Representation
 *
 * Heap
 * -----------------------------------
 *
 * Object-1
 * Object-2
 * Object-3
 * Object-4
 * ...
 *
 * Heap Full
 *
 * New Object
 *      |
 * Allocation Failed
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Not Applicable.
 *
 * Error depends on memory availability.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * OutOfMemoryError is Exception.
 *
 * False.
 *
 * Trap 2:
 * GC guarantees no OOME.
 *
 * False.
 *
 * Trap 3:
 * Only memory leaks cause OOME.
 *
 * False.
 *
 * Trap 4:
 * Heap size is unlimited.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * Continuous object creation.
 *
 * Eventually JVM may throw:
 *
 * OutOfMemoryError
 *
 * NOTE:
 *
 * Run carefully.
 *
 * JVM memory can be limited using:
 *
 * -Xms64m -Xmx64m
 *
 * 10. Output
 *
 * Adding Objects...
 *
 * Exception in thread "main"
 * java.lang.OutOfMemoryError:
 * Java heap space
 *
 * =========================================================
 */
public class OutOfMemoryErrorExample {

    public static void main(String[] args) {

        try {

            List<byte[]> memoryConsumer =
                    new ArrayList<>();

            while (true) {

                memoryConsumer.add(
                        new byte[1024 * 1024]
                );

                System.out.println(
                        "Adding Objects...");
            }

        } catch (OutOfMemoryError error) {

            System.out.println(
                    "OutOfMemoryError Occurred");

            System.out.println(
                    error.getMessage());
        }
    }
}