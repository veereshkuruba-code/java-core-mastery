package com.example.corejava.collections_03;

import java.util.HashSet;
import java.util.Set;

/**
 * =========================================================
 * Topic: HashSet Internals
 * =========================================================
 *
 * 1. Definition
 *
 * HashSet is a collection that stores
 * unique elements.
 *
 * Duplicate values are not allowed.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Aadhaar Number Collection
 *
 * Same Aadhaar number cannot exist twice.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Does NOT allow duplicates.
 *
 * 2. Allows one null value.
 *
 * 3. Does NOT maintain insertion order.
 *
 * 4. Not thread-safe.
 *
 * 5. Backed internally by HashMap.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Which data structure used internally
 * by HashSet?
 * Answer:
 * HashMap.
 *
 * Q2. Does HashSet allow duplicates?
 * Answer:
 * No.
 *
 * Q3. Does HashSet allow null?
 * Answer:
 * Yes, one null value.
 *
 * Q4. Is HashSet synchronized?
 * Answer:
 * No.
 *
 * Q5. Why equals() and hashCode()
 * important in HashSet?
 * Answer:
 * Used to identify duplicates.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * HashSet internally uses:
 *
 * HashMap
 *
 * ---------------------------------------------------------
 *
 * When:
 *
 * hashSet.add("Java");
 *
 * Internally:
 *
 * hashMap.put("Java", PRESENT);
 *
 * PRESENT is a dummy object.
 *
 * ---------------------------------------------------------
 *
 * Duplicate Check:
 *
 * Step 1:
 * hashCode() calculated.
 *
 * Step 2:
 * Bucket located.
 *
 * Step 3:
 * equals() used for comparison.
 *
 * If already exists:
 * insertion rejected.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * HashSet:
 *
 * Java
 * Spring Boot
 * Docker
 *
 * Internally:
 *
 * HashMap
 *
 * Key              Value
 * -----------------------
 * Java          -> PRESENT
 * Spring Boot   -> PRESENT
 * Docker        -> PRESENT
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * add()          -> O(1)
 * remove()       -> O(1)
 * contains()     -> O(1)
 *
 * Worst Case:
 * O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Why duplicates not allowed?
 * Answer:
 * hashCode() + equals() validation.
 *
 * Q2. Does HashSet maintain order?
 * Answer:
 * No.
 *
 * Q3. Which collection allows
 * unique elements only?
 * Answer:
 * HashSet.
 *
 * Q4. How many null values allowed?
 * Answer:
 * One.
 *
 * Q5. What happens if hashCode()
 * not overridden properly?
 * Answer:
 * Duplicate detection may fail.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - unique elements
 * - duplicate prevention
 * - null value support
 *
 * =========================================================
 *
 * 10. Output
 *
 * HashSet :
 * [null, Java, Spring Boot, Docker]
 *
 * Size :
 * 4
 *
 * Contains Java :
 * true
 *
 * =========================================================
 */

public class HashSetInternalExample {

    public static void main(String[] args) {

        Set<String> technologies =
                new HashSet<>();

        technologies.add("Java");
        technologies.add("Spring Boot");
        technologies.add("Docker");

        // Duplicate
        technologies.add("Java");

        // Null allowed
        technologies.add(null);

        System.out.println(
                "HashSet : "
                        + technologies
        );

        System.out.println();

        System.out.println(
                "Size : "
                        + technologies.size()
        );

        System.out.println();

        System.out.println(
                "Contains Java : "
                        + technologies.contains("Java")
        );
    }
}