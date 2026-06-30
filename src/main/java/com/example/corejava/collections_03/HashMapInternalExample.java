package com.example.corejava.collections_03;

import java.util.HashMap;
import java.util.Map;

/**
 * =========================================================
 * Topic: HashMap Internals
 * =========================================================
 *
 * 1. Definition
 *
 * HashMap stores data in:
 *
 * key-value pairs
 *
 * Part of Java Collections Framework.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Student Database
 *
 * Roll Number -> Student Name
 *
 * 101 -> Veeresh
 * 102 -> Rahul
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Stores key-value pairs.
 *
 * 2. Keys must be unique.
 *
 * 3. Values can be duplicate.
 *
 * 4. Allows:
 * - one null key
 * - multiple null values
 *
 * 5. Does NOT maintain insertion order.
 *
 * 6. Not thread-safe.
 *
 * 7. Default capacity:
 *    16
 *
 * 8. Default load factor:
 *    0.75
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Which data structure used internally
 * by HashMap?
 * Answer:
 * Array + LinkedList + Red-Black Tree.
 *
 * Q2. Does HashMap maintain order?
 * Answer:
 * No.
 *
 * Q3. Does HashMap allow null key?
 * Answer:
 * Yes, only one null key.
 *
 * Q4. Is HashMap thread-safe?
 * Answer:
 * No.
 *
 * Q5. Difference between HashMap
 * and Hashtable?
 *
 * HashMap:
 * - Not synchronized
 * - Faster
 * - Allows null
 *
 * Hashtable:
 * - Synchronized
 * - Slower
 * - No null allowed
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * HashMap internally uses:
 *
 * Bucket Array
 *
 * Each bucket contains:
 * - LinkedList
 * OR
 * - Red-Black Tree (Java 8)
 *
 * ---------------------------------------------------------
 *
 * Step 1:
 * hashCode() calculated for key.
 *
 * Step 2:
 * Bucket index calculated.
 *
 * Step 3:
 * Key-value stored inside bucket.
 *
 * ---------------------------------------------------------
 *
 * Collision:
 * Multiple keys mapped to same bucket.
 *
 * Collision handling:
 * - LinkedList (before Java 8)
 * - Red-Black Tree (Java 8)
 *
 * ---------------------------------------------------------
 *
 * Treeification:
 *
 * If bucket size > 8
 * converts to Red-Black Tree.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Bucket Array:
 *
 * Index 0 -> null
 *
 * Index 1 ->
 * [101=Java] -> [121=Spring]
 *
 * Index 2 ->
 * [102=Docker]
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
 * O(n)
 *
 * With Tree:
 * O(log n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Why HashMap fast?
 * Answer:
 * Hashing + bucket indexing.
 *
 * Q2. Why equals() and hashCode()
 * important in HashMap?
 * Answer:
 * Used for bucket calculation and comparison.
 *
 * Q3. What is collision?
 * Answer:
 * Multiple keys mapped to same bucket.
 *
 * Q4. Why load factor used?
 * Answer:
 * To decide resizing threshold.
 *
 * Q5. Why ConcurrentHashMap
 * does not allow null?
 * Answer:
 * To avoid ambiguity during concurrency.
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
 * - null key/value
 *
 * =========================================================
 *
 * 10. Output
 *
 * HashMap :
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

public class HashMapInternalExample {

    public static void main(String[] args) {

        Map<Integer, String> technologies =
                new HashMap<>();

        // put()
        technologies.put(101, "Java");
        technologies.put(102, "Spring Boot");
        technologies.put(103, "Docker");

        System.out.println(
                "HashMap : "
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

        // null key and value
        technologies.put(null, "Kubernetes");
        technologies.put(null, "Kubernetes2");
        technologies.put(104, null);

        System.out.println(
                "With Null Key/Value : "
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
        Map<String,String> stringStringMap= new HashMap<>();
        stringStringMap.put("ab","ab");
        stringStringMap.put("ac","ac");
        stringStringMap.put("ad","ad");
        stringStringMap.put("ae","ae");
        stringStringMap.put(null,"null");
        System.out.println("size "+stringStringMap.size());
        System.out.println(stringStringMap);
        System.out.println("get() "+ stringStringMap.get("ae"));
        stringStringMap.remove("ad");

        for (Map.Entry<String, String> stringStringEntry : stringStringMap.entrySet()) {

            System.out.println("key : "+stringStringEntry.getKey() +" value : "+stringStringEntry.getValue());
        }

    }
}