package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.VolatileFlag;

/**
 * =========================================================
 * Topic: volatile Keyword
 * =========================================================
 *
 * 1. Definition
 *
 * volatile ensures that changes made by
 * one thread are immediately visible
 * to other threads.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Application Shutdown Flag
 *
 * Thread-1:
 * Running continuously
 *
 * Thread-2:
 * Changes stop flag
 *
 * Worker thread should immediately
 * see latest value.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * volatile provides:
 *
 * 1. Visibility
 *
 * Does NOT provide:
 *
 * 2. Atomicity
 *
 * =========================================================
 *
 * Visibility:
 *
 * Thread updates value
 *
 * Other threads immediately see update.
 *
 * =========================================================
 *
 * Atomicity:
 *
 * Operations like:
 *
 * count++
 *
 * are NOT atomic.
 *
 * volatile cannot fix Race Condition.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is volatile?
 *
 * Answer:
 * Ensures visibility of variable changes
 * across threads.
 *
 * ---------------------------------------------------------
 *
 * Q2. Does volatile provide thread safety?
 *
 * Answer:
 * No.
 *
 * Only visibility.
 *
 * ---------------------------------------------------------
 *
 * Q3. Can volatile prevent Race Condition?
 *
 * Answer:
 * No.
 *
 * ---------------------------------------------------------
 *
 * Q4. Difference between volatile and
 * synchronized?
 *
 * Answer:
 *
 * volatile:
 * - Visibility
 * - No locking
 *
 * synchronized:
 * - Visibility
 * - Atomicity
 * - Locking
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Without volatile:
 *
 * Main Memory
 *      |
 *      ▼
 *
 * CPU Cache
 *
 * Thread may read stale value.
 *
 * ---------------------------------------------------------
 *
 * With volatile:
 *
 * Every read/write goes directly
 * to Main Memory.
 *
 * Latest value always visible.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Without volatile:
 *
 * Main Memory
 *    |
 *    ▼
 *
 * Cache-1 -> Thread-1
 *
 * Cache-2 -> Thread-2
 *
 * Possible stale data.
 *
 * ---------------------------------------------------------
 *
 * With volatile:
 *
 * Thread reads latest value
 * from Main Memory.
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
 * Q1. Is volatile thread-safe?
 *
 * Answer:
 * No.
 *
 * ---------------------------------------------------------
 *
 * Q2. Is count++ safe with volatile?
 *
 * Answer:
 * No.
 *
 * count++ is multiple operations.
 *
 * ---------------------------------------------------------
 *
 * Q3. Can volatile replace synchronized?
 *
 * Answer:
 * No.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * Visibility using volatile.
 *
 * =========================================================
 *
 * 10. Output
 *
 * Worker Thread Started...
 *
 * Main Thread Updating Flag...
 *
 * Worker Thread Stopped.
 *
 * =========================================================
 */

public class VolatileKeywordExample {

    public static void main(String[] args)
            throws InterruptedException {

        VolatileFlag flag =
                new VolatileFlag();

        Thread worker = new Thread(() -> {

            System.out.println(
                    "Worker Thread Started..."
            );

            while (flag.isRunning()) {
                System.out.println("running");
                // Simulating work
            }

            System.out.println(
                    "Worker Thread Stopped."
            );
        });

        worker.start();

        Thread.sleep(30);

        System.out.println(
                "Main Thread Updating Flag..."
        );

        flag.setRunning(false);
    }
}