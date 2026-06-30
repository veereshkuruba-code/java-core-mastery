package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.AtomicCounter;

/**
 * =========================================================
 * Topic: AtomicInteger
 * =========================================================
 *
 * 1. Definition
 *
 * AtomicInteger is a thread-safe integer
 * provided by java.util.concurrent.atomic.
 *
 * It performs atomic operations without
 * using synchronized keyword.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Website Visitor Counter
 *
 * Thousands of users visit simultaneously.
 *
 * Counter must be updated safely.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Thread-safe
 *
 * 2. Lock-free implementation
 *
 * 3. Better performance than synchronized
 *    for simple operations.
 *
 * 4. Uses CAS internally.
 *
 * =========================================================
 *
 * CAS
 *
 * Compare And Swap
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is AtomicInteger?
 *
 * Answer:
 * Thread-safe integer implementation.
 *
 * ---------------------------------------------------------
 *
 * Q2. Why use AtomicInteger?
 *
 * Answer:
 * To avoid race condition without
 * synchronized.
 *
 * ---------------------------------------------------------
 *
 * Q3. Is AtomicInteger thread-safe?
 *
 * Answer:
 * Yes.
 *
 * ---------------------------------------------------------
 *
 * Q4. Which package contains AtomicInteger?
 *
 * Answer:
 *
 * java.util.concurrent.atomic
 *
 * ---------------------------------------------------------
 *
 * Q5. Does AtomicInteger use locking?
 *
 * Answer:
 * No.
 *
 * Uses CAS.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * count.incrementAndGet()
 *
 * CAS Logic:
 *
 * Read Current Value
 *
 * Compare Current Value
 *
 * If unchanged:
 * Update Value
 *
 * Else:
 * Retry
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Thread-1
 *     |
 *     ▼
 *
 * AtomicInteger
 *
 *     ▲
 *     |
 *
 * Thread-2
 *
 * Safe concurrent access.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * incrementAndGet()
 * O(1)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. AtomicInteger vs synchronized?
 *
 * Answer:
 *
 * AtomicInteger:
 * - Faster
 * - Lock-free
 *
 * synchronized:
 * - Uses locking
 *
 * ---------------------------------------------------------
 *
 * Q2. Does volatile solve count++ issue?
 *
 * Answer:
 * No.
 *
 * AtomicInteger does.
 *
 * ---------------------------------------------------------
 *
 * Q3. What is CAS?
 *
 * Answer:
 * Compare And Swap.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * Atomic increment
 * Thread-safe counter
 *
 * =========================================================
 *
 * 10. Output
 *
 * Final Count :
 * 2000
 *
 * =========================================================
 */

public class AtomicIntegerExample {

    public static void main(String[] args)
            throws InterruptedException {

        AtomicCounter counter =
                new AtomicCounter();

        Thread thread1 = new Thread(() -> {

            for (int i = 0; i < 100; i++) {
                counter.increment();
            }
        });

        Thread thread2 = new Thread(() -> {

            for (int i = 0; i < 100; i++) {
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(
                "Final Count : "
                        + counter.getCount()
        );
    }

}