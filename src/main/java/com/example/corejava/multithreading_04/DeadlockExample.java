package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.SharedResource;

/**
 * =========================================================
 * Topic: Deadlock
 * =========================================================
 *
 * 1. Definition
 *
 * Deadlock occurs when two or more threads
 * are waiting for each other forever.
 *
 * None of the threads can proceed.
 *
 * Application becomes stuck.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Person A has Pen
 * Person B has Paper
 *
 * Person A waits for Paper.
 * Person B waits for Pen.
 *
 * Both wait forever.
 *
 * Deadlock.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Deadlock happens when:
 *
 * 1. Thread-1 holds Lock-A
 *    and waits for Lock-B
 *
 * 2. Thread-2 holds Lock-B
 *    and waits for Lock-A
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is Deadlock?
 *
 * Answer:
 * Situation where multiple threads
 * wait for each other forever.
 *
 * ---------------------------------------------------------
 *
 * Q2. Is application crashed?
 *
 * Answer:
 * No.
 *
 * Application is stuck.
 *
 * ---------------------------------------------------------
 *
 * Q3. How to avoid Deadlock?
 *
 * Answer:
 * Acquire locks in same order.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Thread-1:
 *
 * Lock Resource-1
 *
 * Wait Resource-2
 *
 * ---------------------------------------------------------
 *
 * Thread-2:
 *
 * Lock Resource-2
 *
 * Wait Resource-1
 *
 * ---------------------------------------------------------
 *
 * Both waiting forever.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Thread-1
 *    |
 *    ▼
 * Resource-1
 *    |
 *    ▼
 * Waiting Resource-2
 *
 *
 * Thread-2
 *    |
 *    ▼
 * Resource-2
 *    |
 *    ▼
 * Waiting Resource-1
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
 * Q1. Race Condition vs Deadlock?
 *
 * Race Condition:
 * - Wrong Data
 *
 * Deadlock:
 * - Threads Stuck
 *
 * ---------------------------------------------------------
 *
 * Q2. Does synchronized cause deadlock?
 *
 * Answer:
 * Improper lock ordering can.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Deadlock Scenario
 *
 * =========================================================
 *
 * 10. Sample Output
 *
 * Thread-1 locked Resource-1
 * Thread-2 locked Resource-2
 *
 * Application hangs...
 *
 * =========================================================
 */

public class DeadlockExample {

    public static void main(String[] args) {

        SharedResource resource1 =
                new SharedResource("Resource-1");

        SharedResource resource2 =
                new SharedResource("Resource-2");

        Thread thread1 = new Thread(() -> {

            synchronized (resource1) {

                System.out.println(
                        "Thread-1 locked Resource-1"
                );

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.println(
                        "Thread-1 waiting for Resource-2"
                );

                synchronized (resource2) {

                    System.out.println(
                            "Thread-1 acquired Resource-2"
                    );
                }
            }

        });

        Thread thread2 = new Thread(() -> {

            synchronized (resource2) {

                System.out.println(
                        "Thread-2 locked Resource-2"
                );

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.println(
                        "Thread-2 waiting for Resource-1"
                );

                synchronized (resource1) {

                    System.out.println(
                            "Thread-2 acquired Resource-1"
                    );
                }
            }

        });

        thread1.start();
        thread2.start();
    }
}