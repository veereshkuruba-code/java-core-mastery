package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.MyLifecycleThread;

/**
 * =========================================================
 * Topic: Thread Lifecycle
 * =========================================================
 *
 * 1. Definition
 *
 * Every thread goes through multiple states
 * during its lifetime.
 *
 * JVM manages these states.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Food Delivery Order
 *
 * NEW
 * -> Order Created
 *
 * RUNNABLE
 * -> Waiting for delivery partner
 *
 * RUNNING
 * -> Delivery in progress
 *
 * WAITING
 * -> Waiting for customer response
 *
 * TERMINATED
 * -> Order delivered
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Java Thread States:
 *
 * 1. NEW
 * 2. RUNNABLE
 * 3. BLOCKED
 * 4. WAITING
 * 5. TIMED_WAITING
 * 6. TERMINATED
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What are thread lifecycle states?
 *
 * Answer:
 *
 * NEW
 * RUNNABLE
 * BLOCKED
 * WAITING
 * TIMED_WAITING
 * TERMINATED
 *
 * ---------------------------------------------------------
 *
 * Q2. Which state after thread creation?
 *
 * Answer:
 * NEW
 *
 * ---------------------------------------------------------
 *
 * Q3. Which state after start()?
 *
 * Answer:
 * RUNNABLE
 *
 * ---------------------------------------------------------
 *
 * Q4. Which state after sleep()?
 *
 * Answer:
 * TIMED_WAITING
 *
 * ---------------------------------------------------------
 *
 * Q5. Which state after execution completes?
 *
 * Answer:
 * TERMINATED
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Thread thread =
 *      new Thread();
 *
 * State:
 *
 * NEW
 *
 * ---------------------------------------------------------
 *
 * thread.start();
 *
 * State:
 *
 * RUNNABLE
 *
 * ---------------------------------------------------------
 *
 * Thread Scheduler picks thread
 *
 * State:
 *
 * RUNNING
 *
 * ---------------------------------------------------------
 *
 * Thread.sleep(1000);
 *
 * State:
 *
 * TIMED_WAITING
 *
 * ---------------------------------------------------------
 *
 * Execution complete
 *
 * State:
 *
 * TERMINATED
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * NEW
 *  |
 *  ▼
 *
 * RUNNABLE
 *  |
 *  ▼
 *
 * RUNNING
 *  |
 *  ▼
 *
 * TIMED_WAITING
 *  |
 *  ▼
 *
 * RUNNABLE
 *  |
 *  ▼
 *
 * TERMINATED
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Not Applicable
 *
 * Controlled by JVM Scheduler.
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Is RUNNING a Thread.State?
 *
 * Answer:
 * No.
 *
 * Official enum contains:
 *
 * RUNNABLE
 *
 * JVM internally schedules execution.
 *
 * ---------------------------------------------------------
 *
 * Q2. Can terminated thread start again?
 *
 * Answer:
 * No.
 *
 * IllegalThreadStateException
 *
 * ---------------------------------------------------------
 *
 * Q3. Does start() immediately run thread?
 *
 * Answer:
 * No.
 *
 * Scheduler decides.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * NEW
 * RUNNABLE
 * TIMED_WAITING
 * TERMINATED
 *
 * =========================================================
 *
 * 10. Sample Output
 *
 * State After Creation:
 * NEW
 *
 * State After Start:
 * RUNNABLE
 *
 * Child Thread Running...
 *
 * State During Sleep:
 * TIMED_WAITING
 *
 * State After Completion:
 * TERMINATED
 *
 * =========================================================
 */

public class ThreadLifecycleExample {

    public static void main(String[] args)
            throws InterruptedException {

        MyLifecycleThread thread =
                new MyLifecycleThread();

        // NEW
        System.out.println(
                "State After Creation : "
                        + thread.getState()
        );

        thread.start();

        // RUNNABLE
        System.out.println(
                "State After Start : "
                        + thread.getState()
        );

        Thread.sleep(500);

        // TIMED_WAITING
        System.out.println(
                "State During Sleep : "
                        + thread.getState()
        );

        thread.join();

        // TERMINATED
        System.out.println(
                "State After Completion : "
                        + thread.getState()
        );
    }
}

