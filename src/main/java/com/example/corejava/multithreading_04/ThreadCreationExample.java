package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.MyThread;

/**
 * =========================================================
 * Topic: Thread Creation
 * =========================================================
 *
 * 1. Definition
 *
 * A Thread is the smallest unit of execution
 * within a process.
 *
 * Java supports multithreading to execute
 * multiple tasks concurrently.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * YouTube Application
 *
 * Thread 1 -> Play Video
 * Thread 2 -> Load Comments
 * Thread 3 -> Download Data
 *
 * All running simultaneously.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Process:
 * - Independent program execution.
 *  (or) A process is a running instance of a program.
 *
 * Thread:
 * - Lightweight process. (or) A
 * thread is the smallest unit of execution within a process.
 *
 * Every Java application starts with:
 *
 * Main Thread
 *
 * =========================================================
 *
 * Thread Creation Approaches
 *
 * 1. Extending Thread Class
 * 2. Implementing Runnable Interface
 *
 * (Runnable is preferred)
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is Thread?
 *
 * Answer:
 * Smallest unit of execution.
 *
 * ---------------------------------------------------------
 *
 * Q2. What is Process?
 *
 * Answer:
 * Independent running program.
 *
 * ---------------------------------------------------------
 *
 * Q3. Difference between Process and Thread?
 *
 * Process:
 * - Heavyweight
 * - Separate memory
 *
 * Thread:
 * - Lightweight
 * - Shared memory
 *
 * ---------------------------------------------------------
 *
 * Q4. How many ways to create thread?
 *
 * Answer:
 * 1. Thread Class
 * 2. Runnable Interface
 *
 * ---------------------------------------------------------
 *
 * Q5. Which is preferred?
 *
 * Answer:
 * Runnable Interface
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * When:
 *
 * thread.start()
 *
 * JVM:
 *
 * 1. Creates new thread.
 * 2. Registers with Thread Scheduler.
 * 3. Calls run() method.
 *
 * ---------------------------------------------------------
 *
 * Never call:
 *
 * thread.run()
 *
 * directly for multithreading.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Process
 *
 * ├── Main Thread
 * ├── Thread-1
 * └── Thread-2
 *
 * All threads share:
 * - Heap Memory
 *
 * Each thread has:
 * - Own Stack
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Not Applicable
 *
 * Thread scheduling controlled by JVM/OS.
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Difference between start() and run()?
 *
 * start():
 * - Creates new thread
 * - Executes concurrently
 *
 * run():
 * - Normal method call
 * - No new thread
 *
 * ---------------------------------------------------------
 *
 * Q2. Does JVM start a main thread?
 *
 * Answer:
 * Yes.
 *
 * Every Java program starts with
 * Main Thread.
 *
 * ---------------------------------------------------------
 *
 * Q3. Can we start same thread twice?
 *
 * Answer:
 * No.
 *
 * IllegalThreadStateException
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Extending Thread
 * - start()
 * - currentThread()
 *
 * =========================================================
 *
 * 10. Output
 *
 * Main Thread : main
 *
 * Child Thread Running :
 * Thread-0
 *
 * =========================================================
 */

public class ThreadCreationExample {

    public static void main(String[] args) {

        System.out.println(
                "Main Thread : "
                        + Thread.currentThread().getName()
        );

        MyThread myThread = new MyThread();

        myThread.start();
    }
}

