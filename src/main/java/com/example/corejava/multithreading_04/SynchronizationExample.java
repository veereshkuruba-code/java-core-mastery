package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.Counter;

/**
 * =========================================================
 * Topic: Synchronization
 * =========================================================
 *
 * 1. Definition
 *
 * Synchronization is a mechanism that ensures
 * only one thread can access a critical section
 * at a time.
 *
 * Used to avoid inconsistent data.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Bank Account
 *
 * Balance = 1000
 *
 * Thread-1 Withdraws 500
 * Thread-2 Withdraws 500
 *
 * Without synchronization:
 * Wrong balance possible.
 *
 * With synchronization:
 * One thread executes at a time.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Synchronization provides:
 *
 * 1. Thread Safety
 * 2. Data Consistency
 * 3. Mutual Exclusion
 *
 * ---------------------------------------------------------
 *
 * Critical Section:
 *
 * Code that accesses shared resource.
 *
 * Example:
 *
 * count++
 *
 * balance = balance - amount
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is Synchronization?
 *
 * Answer:
 * Mechanism that allows only one thread
 * to execute critical section at a time.
 *
 * ---------------------------------------------------------
 *
 * Q2. Why Synchronization needed?
 *
 * Answer:
 * To prevent Race Conditions.
 *
 * ---------------------------------------------------------
 *
 * Q3. Which keyword used?
 *
 * Answer:
 *
 * synchronized
 *
 * ---------------------------------------------------------
 *
 * Q4. Does synchronization improve performance?
 *
 * Answer:
 * No.
 *
 * It improves correctness.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Every Java Object has:
 *
 * Monitor Lock
 *
 * ---------------------------------------------------------
 *
 * synchronized method:
 *
 * Thread-1 acquires lock
 *
 * Thread-2 waits
 *
 * Thread-1 releases lock
 *
 * Thread-2 executes
 *
 * ---------------------------------------------------------
 *
 * Only one thread can hold monitor lock
 * at a time.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Shared Counter
 *
 * Thread-1
 *     |
 *     ▼
 *  Monitor Lock
 *     |
 *     ▼
 * Counter
 *
 * Thread-2
 *     |
 *     ▼
 * Waiting...
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Not Applicable
 *
 * Additional overhead due to locking.
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Does synchronized make code faster?
 *
 * Answer:
 * No.
 *
 * Locking introduces overhead.
 *
 * ---------------------------------------------------------
 *
 * Q2. What is monitor lock?
 *
 * Answer:
 * Internal lock associated with every object.
 *
 * ---------------------------------------------------------
 *
 * Q3. Can multiple threads execute
 * synchronized method simultaneously?
 *
 * Answer:
 * No.
 *
 * For same object.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * synchronized method
 * shared counter
 * thread-safe increment
 *
 * =========================================================
 *
 * 10. Expected Output
 *
 * Final Counter Value :
 * 2000
 *
 * =========================================================
 */

public class SynchronizationExample {

    public static void main(String[] args)
            throws InterruptedException {

        Counter counter = new Counter();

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
                "Final Counter Value : "
                        + counter.getCount()
        );
    }
}

