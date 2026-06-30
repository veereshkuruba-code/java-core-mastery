package com.example.corejava.collections_03;

import java.util.ArrayList;
import java.util.List;

/**
 * =========================================================
 * Topic: ArrayList Internals
 * =========================================================
 *
 * 1. Definition
 *
 * ArrayList is a dynamic array implementation
 * provided in Java Collections Framework.
 *
 * Internally backed by resizable array.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Student attendance list.
 *
 * Students can be:
 * - added
 * - removed
 * - accessed using index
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
 * 4. Fast random access.
 *
 * 5. Slow insertion/deletion in middle.
 *
 * 6. Not thread-safe.
 *
 * 7. Default capacity:
 *    10
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Which data structure used internally
 * by ArrayList?
 * Answer:
 * Dynamic Array.
 *
 * Q2. Is ArrayList thread-safe?
 * Answer:
 * No.
 *
 * Q3. Difference between ArrayList
 * and LinkedList?
 *
 * ArrayList:
 * - Fast access
 * - Slow insertion/deletion
 *
 * LinkedList:
 * - Slow access
 * - Fast insertion/deletion
 *
 * Q4. Does ArrayList allow duplicates?
 * Answer:
 * Yes.
 *
 * Q5. Does ArrayList allow null?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Internally uses:
 *
 * Object[] array
 *
 * ---------------------------------------------------------
 *
 * When capacity becomes full:
 *
 * New Capacity =
 * oldCapacity + (oldCapacity / 2)
 *
 * Example:
 * 10 -> 15 -> 22 -> 33
 *
 * ---------------------------------------------------------
 *
 * During resizing:
 * - new larger array created
 * - old elements copied
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * ArrayList:
 *
 * Object[] array
 *
 * Index:
 * ----------------
 * 0 -> Java
 * 1 -> Spring
 * 2 -> Docker
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * add()                 -> O(1)
 * add(index, element)   -> O(n)
 * get(index)            -> O(1)
 * remove(index)         -> O(n)
 * contains()            -> O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Is ArrayList synchronized?
 * Answer:
 * No.
 *
 * Q2. Why insertion in middle is slow?
 * Answer:
 * Elements need shifting.
 *
 * Q3. Why random access fast?
 * Answer:
 * Backed by array.
 *
 * Q4. What happens during resizing?
 * Answer:
 * New array created and copied.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - add()
 * - get()
 * - remove()
 * - duplicate values
 * - insertion order
 *
 * =========================================================
 *
 * 10. Output
 *
 * ArrayList :
 * [Java, Spring Boot, Docker]
 *
 * First Element : Java
 *
 * After Removal :
 * [Java, Docker]
 *
 * =========================================================
 */

public class ArrayListInternalExample {

    public static void main(String[] args) {

        List<String> technologies =
                new ArrayList<>();

        // add()
        technologies.add("Java");
        technologies.add("Spring Boot");
        technologies.add("Docker");

        System.out.println(
                "ArrayList : "
                        + technologies
        );

        System.out.println();

        // get()
        System.out.println(
                "First Element : "
                        + technologies.get(0)
        );

        System.out.println();

        // remove()
        technologies.remove("Spring Boot");

        System.out.println(
                "After Removal : "
                        + technologies
        );

        List<Integer> integerList= new ArrayList<>();
        integerList.add(12);
        integerList.add(13);
        integerList.add(14);
        System.out.println(integerList);
        System.out.println(integerList.get(0));
        System.out.println(integerList.remove(2));
        System.out.println(integerList.size());
        System.out.println(integerList.contains(12));
    }
}