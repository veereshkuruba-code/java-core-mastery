package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: String Memory Management
 * =========================================================
 *
 * 1. Definition
 *
 * String memory management refers to
 * how JVM stores and manages String objects
 * inside memory.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Library Management
 *
 * Instead of storing duplicate books,
 * library reuses existing copies.
 *
 * Similarly JVM reuses String literals
 * using String Constant Pool.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. String literals stored in:
 *    String Constant Pool (SCP)
 *
 * 2. Objects created using:
 *    new String()
 *    are stored in Heap memory.
 *
 * 3. JVM reuses literals to save memory.
 *
 * 4. Unused String objects are removed
 *    by Garbage Collector.
 *
 * 5. intern() method returns SCP reference.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Where are String literals stored?
 * Answer:
 * Inside String Constant Pool.
 *
 * Q2. Where are objects created using
 * new String() stored?
 * Answer:
 * Heap memory.
 *
 * Q3. Why JVM uses String Pool?
 * Answer:
 * To optimize memory usage.
 *
 * Q4. What is intern() method?
 * Answer:
 * Returns pooled String reference.
 *
 * Q5. How many objects created?
 *
 * String s1 = "Java";
 * String s2 = new String("Java");
 *
 * Answer:
 * Two objects may be created:
 * - one in SCP
 * - one in Heap
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * String Literal:
 *
 * JVM first checks SCP.
 *
 * If literal exists:
 * - existing object reused
 *
 * Else:
 * - new object created in SCP
 *
 * ---------------------------------------------------------
 *
 * new String("Java"):
 *
 * 1. Checks SCP for literal
 * 2. Creates Heap object separately
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * String s1 = "Java";
 *
 * SCP:
 * ----------------
 * "Java" <--- s1
 *
 * ---------------------------------------------------------
 *
 * String s2 = new String("Java");
 *
 * Heap:
 * ----------------
 * Object("Java") <--- s2
 *
 * SCP:
 * ----------------
 * "Java"
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * SCP lookup:
 * O(1)
 *
 * String comparison:
 * O(n)
 *
 * =========================================================
 *
 * 8. Code Example
 *
 * Demonstrates:
 * - SCP memory
 * - Heap memory
 * - intern() behavior
 *
 * =========================================================
 *
 * 9. Output
 *
 * s1 == s2 : false
 *
 * s1 == s3 : true
 *
 * =========================================================
 */

public class StringMemoryManagement {

    public static void main(String[] args) {

        // Stored in SCP
        String s1 = "Java";

        // Creates Heap object
        String s2 = new String("Java");

        // Returns SCP reference
        String s3 = s2.intern();

        System.out.println(
                "s1 == s2 : " + (s1 == s2)
        );

        System.out.println();

        System.out.println(
                "s1 == s3 : " + (s1 == s3)
        );
    }
}