package com.example.corejava.collections_03;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * =========================================================
 * Topic: Queue vs Deque
 * =========================================================
 *
 * 1. Definition
 *
 * Queue:
 * Linear data structure that follows:
 *
 * FIFO
 *
 * First In First Out
 *
 * ---------------------------------------------------------
 *
 * Deque:
 * Double Ended Queue.
 *
 * Elements can be added/removed
 * from both ends.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Queue:
 * People standing in ticket counter line.
 *
 * First person enters first.
 *
 * ---------------------------------------------------------
 *
 * Deque:
 * Train compartments can attach/remove
 * from both ends.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Queue:
 * 1. FIFO structure.
 * 2. Insertion at rear.
 * 3. Deletion from front.
 *
 * Main methods:
 * - offer()
 * - poll()
 * - peek()
 *
 * ---------------------------------------------------------
 *
 * Deque:
 * 1. Supports insertion/removal
 *    from both ends.
 *
 * Main methods:
 * - addFirst()
 * - addLast()
 * - removeFirst()
 * - removeLast()
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is Queue?
 * Answer:
 * FIFO data structure.
 *
 * Q2. What is Deque?
 * Answer:
 * Double Ended Queue.
 *
 * Q3. Difference between Queue and Deque?
 *
 * Queue:
 * - insertion/removal from one side
 *
 * Deque:
 * - insertion/removal from both sides
 *
 * Q4. Which interface supports stack
 * and queue operations?
 * Answer:
 * Deque
 *
 * Q5. Which implementation preferred
 * for Deque?
 * Answer:
 * ArrayDeque
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Queue:
 * LinkedList implementation internally uses:
 * Doubly Linked List.
 *
 * ---------------------------------------------------------
 *
 * ArrayDeque:
 * Internally uses:
 * Resizable Circular Array.
 *
 * Faster than Stack in most cases.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Queue (FIFO):
 *
 * Front
 * ↓
 * Java -> Spring -> Docker
 *                          ↑
 *                         Rear
 *
 * ---------------------------------------------------------
 *
 * Deque:
 *
 * Front ↔ Middle ↔ Rear
 *
 * Operations possible on both ends.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Queue:
 * offer()     -> O(1)
 * poll()      -> O(1)
 * peek()      -> O(1)
 *
 * ---------------------------------------------------------
 *
 * Deque:
 * addFirst()     -> O(1)
 * addLast()      -> O(1)
 * removeFirst()  -> O(1)
 * removeLast()   -> O(1)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Difference between add() and offer()?
 *
 * add():
 * throws exception if insertion fails.
 *
 * offer():
 * returns false if insertion fails.
 *
 * Q2. Why ArrayDeque preferred over Stack?
 * Answer:
 * Better performance and no legacy overhead.
 *
 * Q3. Can Queue allow null?
 * Answer:
 * Depends on implementation.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Queue operations
 * - Deque operations
 * - FIFO behavior
 * - insertion/removal from both ends
 *
 * =========================================================
 *
 * 10. Output
 *
 * Queue :
 * [Java, Spring Boot, Docker]
 *
 * Removed From Queue :
 * Java
 *
 * Queue After Poll :
 * [Spring Boot, Docker]
 *
 * ---------------------------------------------------------
 *
 * Deque :
 * [Java, Spring Boot, Docker]
 *
 * After removeFirst() :
 * [Spring Boot, Docker]
 *
 * After removeLast() :
 * [Spring Boot]
 *
 * =========================================================
 */

public class QueueDequeExample {

    public static void main(String[] args) {

        // Queue Example
        Queue<String> queue =
                new LinkedList<>();

        queue.offer("Java");
        queue.offer("Spring Boot");
        queue.offer("Docker");

        System.out.println(
                "Queue : "
                        + queue
        );

        System.out.println();

        System.out.println(
                "Removed From Queue : "
                        + queue.poll()
        );

        System.out.println();

        System.out.println(
                "Queue After Poll : "
                        + queue
        );

        System.out.println();

        System.out.println(
                "--------------------------------------------------"
        );

        System.out.println();

        // Deque Example
        Deque<String> deque =
                new ArrayDeque<>();

        deque.addFirst("Spring Boot");
        deque.addFirst("Java");
        deque.addLast("Docker");

        System.out.println(
                "Deque : "
                        + deque
        );

        System.out.println();

        deque.removeFirst();

        System.out.println(
                "After removeFirst() : "
                        + deque
        );

        System.out.println();

        deque.removeLast();

        System.out.println(
                "After removeLast() : "
                        + deque
        );
    }
}