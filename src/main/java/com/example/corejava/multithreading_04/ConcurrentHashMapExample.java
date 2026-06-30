package com.example.corejava.multithreading_04;

import java.util.concurrent.ConcurrentHashMap;

/**
 * =========================================================
 * Topic: ConcurrentHashMap Example (Multithreading Perspective)
 * =========================================================
 *
 * 1. Definition
 *
 * ConcurrentHashMap is a thread-safe implementation
 * of the Map interface provided in
 * java.util.concurrent package.
 *
 * It allows multiple threads to perform read and
 * write operations concurrently without causing
 * data inconsistency.
 *
 * It is designed to provide better performance than
 * Hashtable in concurrent environments.
 *
 * 2. Real-world Example
 *
 * Consider an Online Banking System.
 *
 * Multiple users can:
 *
 * - Check account balance (Read)
 * - Deposit money (Write)
 * - Withdraw money (Write)
 *
 * Simultaneously.
 *
 * ConcurrentHashMap ensures thread-safe access
 * without locking the entire map.
 *
 * Account Data = ConcurrentHashMap
 * Users = Threads
 *
 * 3. Important Notes
 *
 * - Thread-safe.
 * - High performance in concurrent environments.
 * - Allows concurrent reads.
 * - Supports concurrent updates.
 * - Does not lock entire map.
 * - Null keys are not allowed.
 * - Null values are not allowed.
 *
 * Common Methods:
 *
 * put()
 * get()
 * remove()
 * replace()
 * putIfAbsent()
 *
 * 4. Interview Questions
 *
 * Q1: Why is HashMap not thread-safe?
 *
 * Answer:
 * Multiple threads can modify HashMap
 * simultaneously leading to data corruption.
 *
 * Q2: Why is Hashtable slower?
 *
 * Answer:
 * Hashtable synchronizes every method,
 * causing unnecessary contention.
 *
 * Q3: Why use ConcurrentHashMap?
 *
 * Answer:
 * It provides thread safety with better
 * concurrency and performance.
 *
 * Q4: Does ConcurrentHashMap allow null keys?
 *
 * Answer:
 * No.
 *
 * Q5: Difference between Hashtable and
 * ConcurrentHashMap?
 *
 * Answer:
 *
 * Hashtable:
 * - Entire table locked
 * - Lower concurrency
 *
 * ConcurrentHashMap:
 * - Fine-grained locking/CAS
 * - Better concurrency
 *
 * Q6: How does ConcurrentHashMap work internally?
 *
 * Answer:
 *
 * Java 7:
 * - Segment-based locking
 *
 * Java 8:
 * - CAS (Compare-And-Swap)
 * - Synchronized at bucket level when needed
 *
 * 5. Internal Working
 *
 * Java 7:
 *
 * Map
 *  |
 *  +--- Segment-1 (Lock)
 *  +--- Segment-2 (Lock)
 *  +--- Segment-3 (Lock)
 *
 * Multiple segments can be accessed simultaneously.
 *
 * Java 8:
 *
 * Bucket Array
 *      |
 *      +--- CAS for updates
 *      +--- Bucket-level synchronization
 *
 * Better scalability and performance.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------------------
 *
 * ConcurrentHashMap
 *
 * Bucket[0]
 * Bucket[1]
 * Bucket[2]
 * Bucket[3]
 *
 * Thread-1 -> Read
 * Thread-2 -> Write
 * Thread-3 -> Read
 *
 * Concurrent access allowed.
 *
 * ------------------------------------------------
 *
 * 7. Time Complexity
 *
 * get()              -> O(1)
 * put()              -> O(1)
 * remove()           -> O(1)
 *
 * Worst Case:
 *
 * O(n)
 *
 * Similar to HashMap.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * ConcurrentHashMap locks entire map.
 *
 * False.
 *
 * Trap 2:
 * Null keys are allowed.
 *
 * False.
 *
 * Trap 3:
 * ConcurrentHashMap is slower than Hashtable.
 *
 * False.
 *
 * Usually much faster.
 *
 * Trap 4:
 * HashMap can safely be used by multiple threads.
 *
 * False.
 *
 * Use ConcurrentHashMap instead.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Thread-safe updates
 * - Concurrent reads
 * - Concurrent writes
 *
 * 10. Output
 *
 * Writer-1 inserted value
 * Writer-2 inserted value
 *
 * Reader-1 => {1=Java, 2=Spring}
 *
 * Final Map:
 * {1=Java, 2=Spring}
 *
 * =========================================================
 */
public class ConcurrentHashMapExample {

    public static void main(String[] args)
            throws InterruptedException {

        ConcurrentHashMap<Integer, String> courseMap =
                new ConcurrentHashMap<>();

        Thread writer1 = new Thread(() -> {

            courseMap.put(1, "Java");

            System.out.println(
                    Thread.currentThread().getName()
                            + " inserted value");

        }, "Writer-1");

        Thread writer2 = new Thread(() -> {

            courseMap.put(2, "Spring");

            System.out.println(
                    Thread.currentThread().getName()
                            + " inserted value");

        }, "Writer-2");

        Thread reader = new Thread(() -> {

            try {

                Thread.sleep(500);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

            System.out.println(
                    Thread.currentThread().getName()
                            + " => " + courseMap);

        }, "Reader-1");

        writer1.start();
        writer2.start();
        reader.start();

        writer1.join();
        writer2.join();
        reader.join();

        System.out.println("\nFinal Map:");
        System.out.println(courseMap);
    }
}