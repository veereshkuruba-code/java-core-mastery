package com.example.corejava.collections_03;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * =========================================================
 * Topic: ConcurrentHashMap
 * =========================================================
 *
 * 1. Definition
 *
 * ConcurrentHashMap is a thread-safe
 * implementation of Map interface.
 *
 * Used in multi-threaded applications.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Online ticket booking system.
 *
 * Multiple users access and update
 * data simultaneously.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Thread-safe.
 *
 * 2. Faster than Hashtable.
 *
 * 3. Does NOT allow:
 * - null key
 * - null value
 *
 * 4. Supports concurrent read/write.
 *
 * 5. Introduced to improve
 * concurrent performance.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Is ConcurrentHashMap thread-safe?
 * Answer:
 * Yes.
 *
 * Q2. Difference between
 * HashMap and ConcurrentHashMap?
 *
 * HashMap:
 * - Not thread-safe
 * - Allows null
 *
 * ConcurrentHashMap:
 * - Thread-safe
 * - No null allowed
 *
 * Q3. Difference between
 * Hashtable and ConcurrentHashMap?
 *
 * Hashtable:
 * - Entire map synchronized
 * - Slower
 *
 * ConcurrentHashMap:
 * - Partial locking
 * - Better performance
 *
 * Q4. Why ConcurrentHashMap
 * does not allow null?
 * Answer:
 * To avoid ambiguity during concurrent access.
 *
 * Q5. Is ConcurrentHashMap fail-fast?
 * Answer:
 * No.
 * It is fail-safe.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Java 7:
 * Uses Segment-based locking.
 *
 * Multiple segments allow
 * parallel operations.
 *
 * ---------------------------------------------------------
 *
 * Java 8:
 * Uses:
 * - CAS (Compare And Swap)
 * - synchronized blocks
 * - bucket-level locking
 *
 * Better concurrency performance.
 *
 * ---------------------------------------------------------
 *
 * Read Operations:
 * Mostly lock-free.
 *
 * Write Operations:
 * Lock specific bucket only.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Bucket Array:
 *
 * Index 0 ->
 * [101=Java]
 *
 * Index 1 ->
 * [102=Spring]
 *
 * Separate bucket locking used.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * put()        -> O(1)
 * get()        -> O(1)
 * remove()     -> O(1)
 *
 * Worst Case:
 * O(log n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Why ConcurrentHashMap faster
 * than Hashtable?
 * Answer:
 * Fine-grained locking.
 *
 * Q2. Why null not allowed?
 * Answer:
 * Concurrent ambiguity prevention.
 *
 * Q3. Is entire map locked during write?
 * Answer:
 * No.
 * Only bucket-level locking.
 *
 * Q4. Is iteration fail-fast?
 * Answer:
 * No. Fail-safe iterator used.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - put()
 * - get()
 * - remove()
 * - iteration
 * - thread-safe map usage
 *
 * =========================================================
 *
 * 10. Output
 *
 * ConcurrentHashMap :
 * {101=Java, 102=Spring Boot, 103=Docker}
 *
 * Get Value :
 * Spring Boot
 *
 * After Removal :
 * {101=Java, 103=Docker}
 *
 * =========================================================
 */

public class ConcurrentHashMapExample {

    public static void main(String[] args) {

        Map<Integer, String> technologies =
                new ConcurrentHashMap<>();

        // put()
        technologies.put(101, "Java");
        technologies.put(102, "Spring Boot");
        technologies.put(103, "Docker");

        System.out.println(
                "ConcurrentHashMap : "
                        + technologies
        );

        System.out.println();

        // get()
        System.out.println(
                "Get Value : "
                        + technologies.get(102)
        );

        System.out.println();

        // remove()
        technologies.remove(102);

        System.out.println(
                "After Removal : "
                        + technologies
        );

        System.out.println();

        // iteration
        for (Map.Entry<Integer, String> entry
                : technologies.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " -> "
                            + entry.getValue()
            );
        }
    }
}