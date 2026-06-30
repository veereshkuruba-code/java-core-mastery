package com.example.corejava.collections_03;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * =========================================================
 * Topic: LinkedHashMap
 * =========================================================
 *
 * 1. Definition
 *
 * LinkedHashMap is a HashMap implementation
 * that maintains insertion order.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Recently Viewed Products.
 *
 * Products should appear in the same order
 * user viewed them.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Maintains insertion order.
 *
 * 2. Stores data as key-value pairs.
 *
 * 3. Allows:
 * - one null key
 * - multiple null values
 *
 * 4. Not thread-safe.
 *
 * 5. Slightly slower than HashMap.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between HashMap
 * and LinkedHashMap?
 *
 * HashMap:
 * - No ordering guarantee
 *
 * LinkedHashMap:
 * - Maintains insertion order
 *
 * Q2. Does LinkedHashMap allow null?
 * Answer:
 * Yes.
 *
 * Q3. Is LinkedHashMap synchronized?
 * Answer:
 * No.
 *
 * Q4. Why LinkedHashMap slower
 * than HashMap?
 * Answer:
 * Extra linked list maintenance.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * LinkedHashMap extends HashMap.
 *
 * Internally uses:
 *
 * HashMap +
 * Doubly Linked List
 *
 * ---------------------------------------------------------
 *
 * HashMap:
 * Fast lookup using buckets.
 *
 * Doubly Linked List:
 * Maintains insertion order.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Bucket Structure:
 *
 * 101=Java
 *    ↓
 * 102=Spring Boot
 *    ↓
 * 103=Docker
 *
 * Insertion order preserved.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * put()        -> O(1)
 * get()        -> O(1)
 * remove()     -> O(1)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Which is faster?
 *
 * HashMap
 *
 * Q2. Which maintains insertion order?
 *
 * LinkedHashMap
 *
 * Q3. Which uses more memory?
 *
 * LinkedHashMap
 *
 * because of doubly linked list.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - insertion order
 * - put()
 * - get()
 * - remove()
 *
 * =========================================================
 *
 * 10. Output
 *
 * LinkedHashMap :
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

public class LinkedHashMapExample {

    public static void main(String[] args) {

        Map<Integer, String> technologies =
                new LinkedHashMap<>();

        technologies.put(101, "Java");
        technologies.put(102, "Spring Boot");
        technologies.put(103, "Docker");

        System.out.println(
                "LinkedHashMap : "
                        + technologies
        );

        System.out.println();

        System.out.println(
                "Get Value : "
                        + technologies.get(102)
        );

        System.out.println();

        technologies.remove(102);

        System.out.println(
                "After Removal : "
                        + technologies
        );
    }
}