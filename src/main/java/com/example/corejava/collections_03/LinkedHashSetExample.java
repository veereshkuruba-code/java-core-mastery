package com.example.corejava.collections_03;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * =========================================================
 * Topic: LinkedHashSet
 * =========================================================
 *
 * 1. Definition
 *
 * LinkedHashSet is a Set implementation
 * that stores unique elements while
 * maintaining insertion order.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Recently Visited Websites.
 *
 * Duplicate URLs not allowed.
 *
 * Order of visit should be maintained.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Does NOT allow duplicates.
 *
 * 2. Maintains insertion order.
 *
 * 3. Allows one null value.
 *
 * 4. Not thread-safe.
 *
 * 5. Internally backed by LinkedHashMap.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between
 * HashSet and LinkedHashSet?
 *
 * HashSet:
 * - No order guarantee
 *
 * LinkedHashSet:
 * - Maintains insertion order
 *
 * Q2. Does LinkedHashSet allow duplicates?
 * Answer:
 * No.
 *
 * Q3. Does LinkedHashSet allow null?
 * Answer:
 * Yes, one null value.
 *
 * Q4. Is LinkedHashSet synchronized?
 * Answer:
 * No.
 *
 * Q5. Which uses more memory?
 *
 * Answer:
 * LinkedHashSet
 *
 * Because insertion order
 * must be maintained.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * LinkedHashSet internally uses:
 *
 * LinkedHashMap
 *
 * ---------------------------------------------------------
 *
 * LinkedHashMap uses:
 *
 * HashMap +
 * Doubly Linked List
 *
 * ---------------------------------------------------------
 *
 * HashMap:
 * Fast lookup
 *
 * Doubly Linked List:
 * Maintains insertion order
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Inserted:
 *
 * Java
 * Spring Boot
 * Docker
 *
 * Linked List:
 *
 * Java
 *   ↓
 * Spring Boot
 *   ↓
 * Docker
 *
 * Order preserved.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * add()         -> O(1)
 * remove()      -> O(1)
 * contains()    -> O(1)
 *
 * Worst Case:
 * O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Difference between
 * HashSet and LinkedHashSet?
 *
 * Answer:
 * Insertion order.
 *
 * Q2. Which is faster?
 *
 * HashSet
 *
 * Slightly faster because
 * no linked list maintenance.
 *
 * Q3. Which consumes more memory?
 *
 * LinkedHashSet
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - insertion order
 * - duplicate prevention
 * - null value support
 *
 * =========================================================
 *
 * 10. Output
 *
 * LinkedHashSet :
 * [Java, Spring Boot, Docker, null]
 *
 * Size :
 * 4
 *
 * =========================================================
 */

public class LinkedHashSetExample {

    public static void main(String[] args) {

        Set<String> technologies =
                new LinkedHashSet<>();

        technologies.add("Java");
        technologies.add("Spring Boot");
        technologies.add("Docker");

        // Duplicate
        technologies.add("Java");

        // Null allowed
        technologies.add(null);

        System.out.println(
                "LinkedHashSet : "
                        + technologies
        );

        System.out.println();

        System.out.println(
                "Size : "
                        + technologies.size()
        );
    }
}