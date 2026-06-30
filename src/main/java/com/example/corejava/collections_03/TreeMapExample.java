package com.example.corejava.collections_03;

import java.util.Map;
import java.util.TreeMap;

/**
 * =========================================================
 * Topic: TreeMap
 * =========================================================
 *
 * 1. Definition
 *
 * TreeMap is a Map implementation
 * that stores key-value pairs in
 * sorted order of keys.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Student Ranking System
 *
 * Rank -> Student
 *
 * Data should always remain sorted.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Stores key-value pairs.
 *
 * 2. Keys are automatically sorted.
 *
 * 3. Does NOT allow null key.
 *
 * 4. Allows multiple null values.
 *
 * 5. Not thread-safe.
 *
 * 6. Slower than HashMap.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Which data structure used internally
 * by TreeMap?
 * Answer:
 * Red-Black Tree.
 *
 * Q2. Does TreeMap maintain insertion order?
 * Answer:
 * No.
 *
 * Q3. How does TreeMap sort data?
 * Answer:
 * Natural ordering or Comparator.
 *
 * Q4. Does TreeMap allow null key?
 * Answer:
 * No.
 *
 * Q5. Difference between
 * HashMap and TreeMap?
 *
 * HashMap:
 * - Unordered
 * - O(1)
 *
 * TreeMap:
 * - Sorted
 * - O(log n)
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * TreeMap internally uses:
 *
 * Red-Black Tree
 *
 * ---------------------------------------------------------
 *
 * Properties:
 *
 * 1. Self-balancing BST
 *
 * 2. Height remains balanced.
 *
 * 3. Search, Insert, Delete
 *    remain efficient.
 *
 * ---------------------------------------------------------
 *
 * Whenever element inserted:
 *
 * Tree automatically balances itself.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Example:
 *
 *          20
 *         /  \
 *       10    30
 *      /        \
 *     5          40
 *
 * Sorted traversal:
 *
 * 5 -> 10 -> 20 -> 30 -> 40
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * put()        -> O(log n)
 * get()        -> O(log n)
 * remove()     -> O(log n)
 * containsKey()-> O(log n)
 *
 * =========================================================
 * 
 * 
 * 8. By default uses Natural Ordering.
 *
 * Examples:
 * 7. Sorting is based on KEY only.
 * Integer -> Ascending
 * String  -> Alphabetical
 *
 *
 *
 * 8. Interview Traps
 *
 * Q1. Why TreeMap slower than HashMap?
 * Answer:
 * Tree traversal required.
 *
 * Q2. Why TreeMap faster than
 * ordinary Binary Search Tree?
 * Answer:
 * Self-balancing Red-Black Tree.
 *
 * Q3. Can TreeMap store custom objects?
 * Answer:
 * Yes.
 *
 * Using:
 * - Comparable
 * - Comparator
 *
 * Q4. Why null key not allowed?
 * Answer:
 * TreeMap must compare keys for sorting.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - automatic sorting
 * - put()
 * - get()
 * - remove()
 *
 * =========================================================
 *
 * 10. Output
 *
 * TreeMap :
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

public class TreeMapExample {

    public static void main(String[] args) {

        Map<Integer, String> technologies =
                new TreeMap<>();

        // Intentionally unsorted insertion
        technologies.put(103, "Docker");
        technologies.put(101, "Java");
        technologies.put(102, "Spring Boot");

        System.out.println(
                "TreeMap : "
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