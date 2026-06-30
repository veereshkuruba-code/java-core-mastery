package com.example.corejava.collections_03;

import java.util.LinkedList;

/**
 * =========================================================
 * Topic: LinkedList
 * =========================================================
 *
 * 1. Definition
 *
 * LinkedList is a linear data structure
 * where elements are connected using nodes.
 *
 * Each node contains:
 * - data
 * - reference to next node
 * - reference to previous node
 *
 * Java LinkedList internally uses
 * Doubly Linked List.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Train compartments connected together.
 *
 * Each compartment knows:
 * - previous compartment
 * - next compartment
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
 * 4. Fast insertion/deletion.
 *
 * 5. Slow random access.
 *
 * 6. Implements:
 * - List
 * - Deque
 * - Queue
 *
 * 7. Not thread-safe.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Which data structure used internally
 * by LinkedList?
 * Answer:
 * Doubly Linked List.
 *
 * Q2. Is LinkedList thread-safe?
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
 * Q4. Does LinkedList allow duplicates?
 * Answer:
 * Yes.
 *
 * Q5. Does LinkedList allow null?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * LinkedList internally uses:
 *
 * Node structure:
 *
 * previous | data | next
 *
 * ---------------------------------------------------------
 *
 * Insertion/deletion:
 * - node references updated
 *
 * No shifting required.
 *
 * ---------------------------------------------------------
 *
 * Random access:
 * Traversal required from:
 * - head
 * - tail
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Head
 *  ↓
 * [null|Java|*] <-> [*|Spring|*]
 *                  <-> [*|Docker|null]
 *                                      ↑
 *                                     Tail
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * add()                 -> O(1)
 * addFirst()            -> O(1)
 * addLast()             -> O(1)
 * get(index)            -> O(n)
 * remove()              -> O(1)
 * contains()            -> O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Why LinkedList access slow?
 * Answer:
 * Traversal required.
 *
 * Q2. Why insertion/deletion fast?
 * Answer:
 * Only node references updated.
 *
 * Q3. Which consumes more memory?
 * Answer:
 * LinkedList
 * because extra node references stored.
 *
 * Q4. When should LinkedList preferred?
 * Answer:
 * Frequent insertion/deletion operations.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - add()
 * - addFirst()
 * - addLast()
 * - remove()
 * - insertion order
 *
 * =========================================================
 *
 * 10. Output
 *
 * LinkedList :
 * [Java, Spring Boot, Docker]
 *
 * First Element : Java
 *
 * Last Element : Docker
 *
 * After Removal :
 * [Java, Docker]
 *
 * =========================================================
 */

public class LinkedListExample {

    public static void main(String[] args) {

        LinkedList<String> technologies =
                new LinkedList<>();

        // add()
        technologies.add("Spring Boot");

        // addFirst()
        technologies.addFirst("Java");

        // addLast()
        technologies.addLast("Docker");

        System.out.println(
                "LinkedList : "
                        + technologies
        );

        System.out.println();

        // getFirst()
        System.out.println(
                "First Element : "
                        + technologies.getFirst()
        );

        System.out.println();

        // getLast()
        System.out.println(
                "Last Element : "
                        + technologies.getLast()
        );

        System.out.println();

        // remove()
        technologies.remove("Spring Boot");

        System.out.println(
                "After Removal : "
                        + technologies
        );

        LinkedList<Integer> linkedList= new LinkedList<>();
        linkedList.add(2);
        linkedList.add(23);
        linkedList.add(4);
        linkedList.add(24);
        linkedList.addFirst(1);
        System.out.println(linkedList);
        linkedList.addLast(100);
        System.out.println(linkedList);
        linkedList.remove(3);
        System.out.println(linkedList);
        // Add in middle
        linkedList.add(3, 999);
        System.out.println(linkedList);
    }
}