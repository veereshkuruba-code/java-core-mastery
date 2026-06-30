package com.example.corejava.multithreading_04;

import java.util.concurrent.CountDownLatch;

/**
 * =========================================================
 * Topic: CountDownLatch Example
 * =========================================================
 *
 * 1. Definition
 *
 * CountDownLatch is a synchronization utility introduced
 * in Java 5 under java.util.concurrent package.
 *
 * It allows one or more threads to wait until a set of
 * operations being performed by other threads completes.
 *
 * CountDownLatch works using a counter.
 *
 * When the counter reaches zero, waiting threads are released.
 *
 * 2. Real-world Example
 *
 * Imagine a cricket match.
 *
 * Team Bus waits until:
 * - Player 1 arrives
 * - Player 2 arrives
 * - Player 3 arrives
 *
 * Once all players arrive, the bus starts.
 *
 * Bus = Waiting Thread
 * Players = Worker Threads
 * CountDownLatch Counter = Number of Players
 *
 * 3. Important Notes
 *
 * - Located in java.util.concurrent package.
 * - One-time use synchronization aid.
 * - Counter cannot be reset.
 * - Thread-safe.
 * - Used for coordinating multiple threads.
 *
 * Important Methods:
 *
 * countDown()
 * await()
 * getCount()
 *
 * Constructor:
 *
 * CountDownLatch latch =
 *      new CountDownLatch(count);
 *
 * 4. Interview Questions
 *
 * Q1: What is CountDownLatch?
 *
 * Answer:
 * A synchronization utility that allows threads
 * to wait until a set of operations completes.
 *
 * Q2: What does await() do?
 *
 * Answer:
 * Causes current thread to wait until count becomes zero.
 *
 * Q3: What does countDown() do?
 *
 * Answer:
 * Decrements the counter by one.
 *
 * Q4: Can CountDownLatch be reused?
 *
 * Answer:
 * No.
 *
 * Once count reaches zero, it cannot be reset.
 *
 * Q5: Which class should be used if reset functionality
 * is required?
 *
 * Answer:
 * CyclicBarrier.
 *
 * Q6: Is CountDownLatch thread-safe?
 *
 * Answer:
 * Yes.
 *
 * 5. Internal Working
 *
 * Initial Count = 3
 *
 * Worker-1 finishes
 * countDown()
 *
 * Count = 2
 *
 * Worker-2 finishes
 * countDown()
 *
 * Count = 1
 *
 * Worker-3 finishes
 * countDown()
 *
 * Count = 0
 *
 * Waiting thread released.
 *
 * Flow:
 *
 * Worker Threads
 *       |
 * countDown()
 *       |
 * Count Reaches Zero
 *       |
 * await() Released
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ---------------------------------------
 *
 * CountDownLatch
 *      count = 3
 *
 * Worker-1
 * Worker-2
 * Worker-3
 *
 * Main Thread
 *      |
 *      +---- Waiting on await()
 *
 * ---------------------------------------
 *
 * After Completion:
 *
 * CountDownLatch
 *      count = 0
 *
 * Main Thread Continues
 *
 * ---------------------------------------
 *
 * 7. Time Complexity
 *
 * countDown()      -> O(1)
 * getCount()       -> O(1)
 * await()          -> O(1)
 *
 * Internal synchronization handled efficiently
 * by JVM concurrency utilities.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * CountDownLatch and CyclicBarrier are same.
 *
 * False.
 *
 * CountDownLatch:
 * - One-time use
 *
 * CyclicBarrier:
 * - Reusable
 *
 * Trap 2:
 * await() decreases count.
 *
 * False.
 *
 * countDown() decreases count.
 *
 * Trap 3:
 * Counter can be reset.
 *
 * False.
 *
 * Trap 4:
 * Multiple threads cannot wait on same latch.
 *
 * False.
 *
 * Multiple threads can wait on the same latch.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - CountDownLatch
 * - countDown()
 * - await()
 * - Thread coordination
 *
 * 10. Output
 *
 * Main Thread Waiting...
 *
 * Worker-1 completed task
 * Worker-2 completed task
 * Worker-3 completed task
 *
 * All workers completed.
 * Main Thread Resumed.
 *
 * =========================================================
 */
public class CountDownLatchExample {

    public static void main(String[] args) throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(3);

        Runnable worker = () -> {

            try {

                Thread.sleep(2000);

                System.out.println(
                        Thread.currentThread().getName()
                                + " completed task");

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            } finally {

                latch.countDown();
            }
        };

        new Thread(worker, "Worker-1").start();
        new Thread(worker, "Worker-2").start();
        new Thread(worker, "Worker-3").start();

        System.out.println("Main Thread Waiting...");

        latch.await();

        System.out.println("\nAll workers completed.");
        System.out.println("Main Thread Resumed.");
    }
}