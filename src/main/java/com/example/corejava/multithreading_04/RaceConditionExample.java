package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.UnsafeCounter;

/**
 * =========================================================
 * Topic: Race Condition
 * =========================================================
 *
 * 1. Definition
 *
 * Race Condition occurs when multiple threads
 * access and modify shared data simultaneously,
 * causing unpredictable results.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Bank Account Balance
 *
 * Current Balance:
 * 1000
 *
 * Thread-1 withdraws 500
 * Thread-2 withdraws 500
 *
 * Both access balance at same time.
 *
 * Final balance may become incorrect.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Race Condition happens when:
 *
 * 1. Shared Resource exists
 *
 * 2. Multiple Threads access it
 *
 * 3. At least one thread modifies data
 *
 * 4. No synchronization used
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is Race Condition?
 *
 * Answer:
 * Multiple threads modify shared data
 * simultaneously causing inconsistent results.
 *
 * ---------------------------------------------------------
 *
 * Q2. Why does Race Condition occur?
 *
 * Answer:
 * Lack of synchronization.
 *
 * ---------------------------------------------------------
 *
 * Q3. How to prevent Race Condition?
 *
 * Answer:
 * - synchronized
 * - AtomicInteger
 * - Locks
 *
 * ---------------------------------------------------------
 *
 * Q4. Is count++ atomic?
 *
 * Answer:
 * No.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Assume:
 *
 * count = 5
 *
 * ---------------------------------------------------------
 *
 * Thread-1:
 *
 * Read count
 * 5
 *
 * ---------------------------------------------------------
 *
 * Thread-2:
 *
 * Read count
 * 5
 *
 * ---------------------------------------------------------
 *
 * Thread-1:
 *
 * Increment
 *
 * 6
 *
 * Write 6
 *
 * ---------------------------------------------------------
 *
 * Thread-2:
 *
 * Increment
 *
 * 6
 *
 * Write 6
 *
 * ---------------------------------------------------------
 *
 * Expected:
 *
 * 7
 *
 * Actual:
 *
 * 6
 *
 * Race Condition occurred.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Shared Heap
 *
 * count = 5
 *
 *     ▲
 *     │
 *
 * Thread-1
 *
 * Thread-2
 *
 * Both accessing same variable.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Not Applicable
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Is count++ atomic?
 *
 * Answer:
 * No.
 *
 * ---------------------------------------------------------
 *
 * Internally:
 *
 * read
 * increment
 * write
 *
 * 3 operations.
 *
 * ---------------------------------------------------------
 *
 * Q2. Can Race Condition happen
 * in single-threaded application?
 *
 * Answer:
 * No.
 *
 * ---------------------------------------------------------
 *
 * Q3. Is Race Condition same as Deadlock?
 *
 * Answer:
 * No.
 *
 * Race Condition:
 * Wrong data.
 *
 * Deadlock:
 * Threads stuck forever.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * Race Condition
 *
 * =========================================================
 *
 * 10. Sample Output
 *
 * Final Counter Value :
 *
 * 1735
 *
 * 1894
 *
 * 1972
 *
 * Every run may produce
 * different result.
 *
 * =========================================================
 */

public class RaceConditionExample {

    public static void main(String[] args)
            throws InterruptedException {

        UnsafeCounter counter =
                new UnsafeCounter();

        Thread thread1 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        Thread thread2 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(
                "Final Counter Value : "
                        + counter.getCount()
        );
    }
}

