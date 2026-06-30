package com.example.corejava.collections_03;

import java.util.PriorityQueue;

/**
 * =========================================================
 * Topic: PriorityQueue
 * =========================================================
 *
 * 1. Definition
 *
 * PriorityQueue is a queue implementation
 * where elements are processed based on
 * priority instead of insertion order.
 *
 * By default:
 * Smallest element gets highest priority.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Hospital emergency system.
 *
 * Critical patients treated first
 * based on priority.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Does NOT maintain insertion order.
 *
 * 2. Internally uses:
 *    Binary Heap
 *
 * 3. Default behavior:
 *    Min Heap
 *
 * 4. Null values not allowed.
 *
 * 5. Duplicate elements allowed.
 *
 * 6. Not thread-safe.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Which data structure used internally
 * by PriorityQueue?
 * Answer:
 * Binary Heap.
 *
 * Q2. Does PriorityQueue maintain
 * insertion order?
 * Answer:
 * No.
 *
 * Q3. Does PriorityQueue allow null?
 * Answer:
 * No.
 *
 * Q4. What is default ordering?
 * Answer:
 * Natural ordering (Min Heap).
 *
 * Q5. How to create Max Heap?
 * Answer:
 * Using custom Comparator.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * PriorityQueue internally uses:
 *
 * Binary Heap
 *
 * ---------------------------------------------------------
 *
 * Parent-child relationship:
 *
 * Parent <= Child
 *
 * for Min Heap.
 *
 * ---------------------------------------------------------
 *
 * Insertion:
 * Heapify Up
 *
 * Deletion:
 * Heapify Down
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Min Heap:
 *
 *          1
 *        /   \
 *       2     4
 *      / \
 *     5   3
 *
 * Root element always highest priority.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * offer()      -> O(log n)
 * poll()       -> O(log n)
 * peek()       -> O(1)
 * contains()   -> O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Why PriorityQueue output appears unordered?
 * Answer:
 * Heap structure maintained internally,
 * not full sorting.
 *
 * Q2. Which element removed first?
 * Answer:
 * Highest priority element.
 *
 * Q3. Can we iterate in sorted order?
 * Answer:
 * No guarantee during iteration.
 *
 * Q4. Difference between Queue and PriorityQueue?
 *
 * Queue:
 * FIFO
 *
 * PriorityQueue:
 * Priority-based ordering
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - offer()
 * - poll()
 * - peek()
 * - priority ordering
 *
 * =========================================================
 *
 * 10. Output
 *
 * PriorityQueue :
 * [1, 2, 4, 5, 3]
 *
 * Top Priority :
 * 1
 *
 * Removed :
 * 1
 *
 * Queue After Poll :
 * [2, 3, 4, 5]
 *
 * =========================================================
 */

public class PriorityQueueExample {

    public static void main(String[] args) {

        PriorityQueue<Integer> priorityQueue =
                new PriorityQueue<>();

        // offer()
        priorityQueue.offer(5);
        priorityQueue.offer(2);
        priorityQueue.offer(1);
        priorityQueue.offer(4);
        priorityQueue.offer(3);

        System.out.println(
                "PriorityQueue : "
                        + priorityQueue
        );

        System.out.println();

        // peek()
        System.out.println(
                "Top Priority : "
                        + priorityQueue.peek()
        );

        System.out.println();

        // poll()
        System.out.println(
                "Removed : "
                        + priorityQueue.poll()
        );

        System.out.println();

        System.out.println(
                "Queue After Poll : "
                        + priorityQueue
        );

        PriorityQueue<Integer> integers = new PriorityQueue<>();
        integers.offer(34);
        integers.offer(4);
        integers.offer(9);
        integers.offer(3);
        integers.offer(22);
        System.out.println(integers);

        // peek()
        System.out.println(
                " integers Top Priority : "
                        + integers.peek()
        );

        // poll()
        System.out.println(
                " integers Top Priority : "
                        + integers.poll()
        );

        System.out.println(integers);
    }
}