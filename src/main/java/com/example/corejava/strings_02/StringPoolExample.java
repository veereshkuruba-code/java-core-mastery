package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: String Pool
 * =========================================================
 *
 * 1. Definition
 *
 * String Pool is a special memory area
 * inside Heap memory.
 *
 * JVM stores string literals in the pool
 * to reuse objects and save memory.
 *
 * Also called:
 * String Constant Pool (SCP)
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * If multiple people use same book,
 * library keeps only one copy.
 *
 * Similarly JVM reuses same String literal.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. String literals are stored in SCP.
 *
 * 2. Duplicate literals are reused.
 *
 * 3. String objects created using new keyword
 *    are stored in Heap memory.
 *
 * 4. intern() method moves string
 *    to String Pool.
 *
 * 5. SCP improves memory optimization.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is String Pool?
 * Answer:
 * Special memory area used to store
 * string literals.
 *
 * Q2. Why String Pool used?
 * Answer:
 * To optimize memory by reusing objects.
 *
 * Q3. Where are string literals stored?
 * Answer:
 * Inside String Constant Pool.
 *
 * Q4. Where are objects created using
 * new String() stored?
 * Answer:
 * Heap memory.
 *
 * Q5. What does intern() method do?
 * Answer:
 * Adds string into SCP and returns
 * pooled reference.
 *
 * Q6. How many objects are created?
 *
 * String s1 = "Java";
 * String s2 = "Java";
 *
 * Answer:
 * Only one object in SCP.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * String literals first check SCP.
 *
 * If literal already exists:
 * - existing reference returned
 *
 * Else:
 * - new object created in SCP
 *
 * new String("Java"):
 * - creates object in Heap memory
 * - literal may exist in SCP
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * String s1 = "Java";
 * String s2 = "Java";
 *
 * SCP:
 * ----------------
 * "Java"  <--- s1
 *          <--- s2
 *
 * Only one object created.
 *
 * ---------------------------------------------------------
 *
 * String s3 = new String("Java");
 *
 * Heap:
 * ----------------
 * Object("Java") <--- s3
 *
 * SCP:
 * ----------------
 * "Java"
 *
 * Two objects may exist.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * String literal lookup in SCP:
 * O(1)
 *
 * =========================================================
 *
 * 8. Code Example
 *
 * Demonstrates:
 * - SCP reuse
 * - Heap object creation
 * - intern() usage
 *
 * =========================================================
 *
 * 9. Output
 *
 * s1 == s2 : true
 *
 * s1 == s3 : false
 *
 * s1 == s4 : true
 *
 * =========================================================
 */

public class StringPoolExample {

    public static void main(String[] args) {

        // Stored in String Pool
        String s1 = "Java";

        // Reuses existing SCP object
        String s2 = "Java";

        // Creates new object in Heap
        String s3 = new String("Java");

        // intern() returns SCP reference
        String s4 = s3.intern();

        System.out.println(
                "s1 == s2 : " + (s1 == s2)
        );

        System.out.println();

        System.out.println(
                "s1 == s3 : " + (s1 == s3)
        );

        System.out.println();

        System.out.println(
                "s1 == s4 : " + (s1 == s4)
        );
    }
}