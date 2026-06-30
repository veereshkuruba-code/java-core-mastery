package com.example.corejava.collections_03;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/**
 * =========================================================
 * Topic: Map vs HashMap vs Hashtable
 * =========================================================
 *
 * 1. Definition
 *
 * Map:
 * Interface representing key-value pairs.
 *
 * HashMap:
 * Most commonly used implementation
 * of Map interface.
 *
 * Hashtable:
 * Legacy synchronized implementation
 * of Map interface.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Employee Directory
 *
 * Employee Id -> Employee Name
 *
 * 101 -> Veeresh
 * 102 -> Rahul
 *
 * Map:
 * Contract
 *
 * HashMap:
 * Modern implementation
 *
 * Hashtable:
 * Older thread-safe implementation
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Map:
 *
 * 1. Interface
 *
 * 2. Cannot create object directly.
 *
 * Example:
 *
 * Map<Integer,String> map;
 *
 * ---------------------------------------------------------
 *
 * HashMap:
 *
 * 1. Implements Map.
 *
 * 2. Not synchronized.
 *
 * 3. Faster.
 *
 * 4. Allows:
 * - one null key
 * - multiple null values
 *
 * ---------------------------------------------------------
 *
 * Hashtable:
 *
 * 1. Implements Map.
 *
 * 2. Synchronized.
 *
 * 3. Slower.
 *
 * 4. Does NOT allow:
 * - null key
 * - null value
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Can we create Map object?
 *
 * Answer:
 * No.
 *
 * Map is an interface.
 *
 * ---------------------------------------------------------
 *
 * Q2. Difference between
 * HashMap and Hashtable?
 *
 * HashMap:
 * - Not synchronized
 * - Faster
 * - Allows null
 *
 * Hashtable:
 * - Synchronized
 * - Slower
 * - No null
 *
 * ---------------------------------------------------------
 *
 * Q3. Which is preferred nowadays?
 *
 * Answer:
 * HashMap
 *
 * ---------------------------------------------------------
 *
 * Q4. Which is thread-safe?
 *
 * Answer:
 * Hashtable
 *
 * ---------------------------------------------------------
 *
 * Q5. What is better than Hashtable
 * in modern applications?
 *
 * Answer:
 * ConcurrentHashMap
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Map:
 *
 * Only defines contract.
 *
 * ---------------------------------------------------------
 *
 * HashMap:
 *
 * Internally uses:
 *
 * Array
 * + LinkedList
 * + Red Black Tree
 *
 * ---------------------------------------------------------
 *
 * Hashtable:
 *
 * Similar to HashMap
 * but methods synchronized.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Key -> Value
 *
 * 101 -> Java
 * 102 -> Spring
 * 103 -> Docker
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * HashMap:
 *
 * put()      -> O(1)
 * get()      -> O(1)
 * remove()   -> O(1)
 *
 * ---------------------------------------------------------
 *
 * Hashtable:
 *
 * put()      -> O(1)
 * get()      -> O(1)
 * remove()   -> O(1)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Why Map reference preferred?
 *
 * Map<Integer,String> map =
 *      new HashMap<>();
 *
 * Answer:
 * Programming to interface.
 *
 * ---------------------------------------------------------
 *
 * Q2. Which allows one null key?
 *
 * Answer:
 * HashMap
 *
 * ---------------------------------------------------------
 *
 * Q3. Which allows null values?
 *
 * Answer:
 * HashMap
 *
 * ---------------------------------------------------------
 *
 * Q4. Which throws NullPointerException?
 *
 * Answer:
 * Hashtable
 *
 * when null key/value inserted.
 *
 * ---------------------------------------------------------
 *
 * Q5. Which should be used today?
 *
 * Single Thread:
 * HashMap
 *
 * Multi Thread:
 * ConcurrentHashMap
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Map reference
 * - HashMap
 * - Hashtable
 *
 * =========================================================
 *
 * 10. Output
 *
 * HashMap :
 * {101=Java, 102=Spring Boot}
 *
 * Hashtable :
 * {101=Java, 102=Spring Boot}
 *
 * =========================================================
 */

public class MapVsHashMapVsHashtable {

    public static void main(String[] args) {

        // Programming to Interface
        Map<Integer, String> hashMap =
                new HashMap<>();

        hashMap.put(101, "Java");
        hashMap.put(102, "Spring Boot");

        // Allowed
        hashMap.put(null, "Docker");
        hashMap.put(103, null);

        System.out.println(
                "HashMap : "
                        + hashMap
        );

        System.out.println();

        Hashtable<Integer, String> hashtable =
                new Hashtable<>();

        hashtable.put(101, "Java");
        hashtable.put(102, "Spring Boot");

        System.out.println(
                "Hashtable : "
                        + hashtable
        );

        System.out.println();

        /*
         * Uncomment to see:
         *
         * NullPointerException
         */

//         hashtable.put(null, "Docker");
//         hashtable.put(103, null);
    }
}