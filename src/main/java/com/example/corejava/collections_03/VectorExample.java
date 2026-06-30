package com.example.corejava.collections_03;

import java.util.Vector;

/**
 * =========================================================
 * Topic: Vector
 * =========================================================
 *
 * 1. Definition
 *
 * Vector is a dynamic array implementation
 * in Java Collections Framework.
 *
 * Similar to ArrayList but synchronized.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Shared task list accessed by
 * multiple users simultaneously.
 *
 * Requires thread safety.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Maintains insertion order.
 *
 * 2. Allows duplicate elements.
 *
 * 3. Allows null values.
 *
 * 4. Thread-safe.
 *
 * 5. Slower than ArrayList
 * because methods are synchronized.
 *
 * 6. Legacy class.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between
 * Vector and ArrayList?
 *
 * Vector:
 * - Thread-safe
 * - Synchronized
 * - Slower
 *
 * ArrayList:
 * - Not thread-safe
 * - Faster
 *
 * Q2. Is Vector synchronized?
 * Answer:
 * Yes.
 *
 * Q3. Why Vector slower than ArrayList?
 * Answer:
 * Due to synchronization overhead.
 *
 * Q4. Does Vector allow duplicates?
 * Answer:
 * Yes.
 *
 * Q5. Does Vector allow null?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Vector internally uses:
 *
 * Object[] array
 *
 * ---------------------------------------------------------
 *
 * Methods are synchronized.
 *
 * Only one thread can access method
 * at a time.
 *
 * ---------------------------------------------------------
 *
 * Resizing:
 *
 * Default capacity:
 * 10
 *
 * Capacity doubles during resizing.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Object[] array
 *
 * Index:
 * ----------------
 * 0 -> Java
 * 1 -> Spring Boot
 * 2 -> Docker
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * add()                 -> O(1)
 * get(index)            -> O(1)
 * remove(index)         -> O(n)
 * contains()            -> O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Is Vector fully thread-safe?
 * Answer:
 * Methods are synchronized,
 * but compound operations may still
 * need external synchronization.
 *
 * Q2. Which is preferred now?
 * Answer:
 * ArrayList preferred in modern applications.
 *
 * Q3. Why Vector called legacy class?
 * Answer:
 * Introduced before Collections Framework.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - add()
 * - add(index, element)
 * - remove()
 * - synchronized collection behavior
 *
 * =========================================================
 *
 * 10. Output
 *
 * Vector :
 * [Java, Spring Boot, Docker]
 *
 * After Middle Insert :
 * [Java, Kubernetes, Spring Boot, Docker]
 *
 * After Removal :
 * [Java, Kubernetes, Docker]
 *
 * =========================================================
 */

public class VectorExample {

    public static void main(String[] args) {

        Vector<String> technologies =
                new Vector<>();

        // add()
        technologies.add("Java");
        technologies.add("Spring Boot");
        technologies.add("Docker");

        System.out.println(
                "Vector : "
                        + technologies
        );

        System.out.println();

        // add(index, element)
        technologies.add(1, "Kubernetes");

        System.out.println(
                "After Middle Insert : "
                        + technologies
        );

        System.out.println();

        // remove()
        technologies.remove("Spring Boot");

        System.out.println(
                "After Removal : "
                        + technologies
        );
    }
}