package com.example.corejava.multithreading_04;

/**
 * =========================================================
 * Topic: Join Method Example
 * =========================================================
 *
 * 1. Definition
 *
 * join() is a method of the Thread class that allows
 * one thread to wait until another thread completes
 * its execution.
 *
 * It is commonly used when the main thread depends
 * on the result of a worker thread.
 *
 * Method Signatures:
 *
 * join()
 * join(long millis)
 * join(long millis, int nanos)
 *
 * 2. Real-world Example
 *
 * Consider a Project Manager and Developers.
 *
 * Developers must complete their work first.
 *
 * Only after all developers finish, the manager
 * can prepare the final project report.
 *
 * Developers = Worker Threads
 * Manager = Main Thread
 * join() = Waiting Mechanism
 *
 * 3. Important Notes
 *
 * - Defined in Thread class.
 * - Causes current thread to wait.
 * - Used for thread coordination.
 * - Frequently used by the main thread.
 * - Throws InterruptedException.
 *
 * Syntax:
 *
 * thread.join();
 *
 * Main thread waits until thread completes.
 *
 * 4. Interview Questions
 *
 * Q1: What does join() do?
 *
 * Answer:
 * Makes the current thread wait until the
 * target thread completes execution.
 *
 * Q2: Does join() stop a thread?
 *
 * Answer:
 * No.
 *
 * It only makes another thread wait.
 *
 * Q3: Which thread waits when join() is called?
 *
 * Answer:
 * The thread that invokes join().
 *
 * Example:
 *
 * main thread
 *      |
 *      +---- worker.join()
 *
 * Main thread waits.
 *
 * Q4: Difference between join() and sleep()?
 *
 * Answer:
 *
 * sleep():
 * - Waits for a specified time
 * - Does not depend on another thread
 *
 * join():
 * - Waits for another thread to complete
 *
 * Q5: Can join() cause deadlock?
 *
 * Answer:
 * Yes, if threads wait on each other incorrectly.
 *
 * 5. Internal Working
 *
 * Main Thread
 *      |
 *      +---- starts Worker Thread
 *      |
 *      +---- join()
 *                |
 *                +---- waits
 *
 * Worker completes
 *
 * Main Thread resumes
 *
 * Flow:
 *
 * Main Thread
 *      |
 * start()
 *      |
 * Worker Thread
 *      |
 * join()
 *      |
 * Wait
 *      |
 * Worker Ends
 *      |
 * Resume
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -------------------------------------
 *
 * Main Thread
 *      |
 *      +---- Waiting (join)
 *
 * Worker Thread
 *      |
 *      +---- Running
 *
 * -------------------------------------
 *
 * After Completion
 *
 * Main Thread
 *      |
 *      +---- Resumed
 *
 * -------------------------------------
 *
 * 7. Time Complexity
 *
 * join() -> O(1)
 *
 * Waiting duration depends on target
 * thread execution time.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * join() stops another thread.
 *
 * False.
 *
 * Trap 2:
 * join() and sleep() are same.
 *
 * False.
 *
 * Trap 3:
 * join() guarantees parallel execution.
 *
 * False.
 *
 * Trap 4:
 * join() does not throw exception.
 *
 * False.
 *
 * InterruptedException must be handled.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Thread creation
 * - join()
 * - Main thread waiting
 *
 * 10. Output
 *
 * Main Thread Started
 *
 * Worker Thread Started
 * Worker Thread Completed
 *
 * Main Thread Resumed
 *
 * =========================================================
 */
public class JoinMethodExample {

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("Main Thread Started\n");

        Thread worker = new Thread(() -> {

            System.out.println("Worker Thread Started");

            try {

                Thread.sleep(3000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

            System.out.println("Worker Thread Completed");

        });

        worker.start();

        worker.join();

        System.out.println("\nMain Thread Resumed");
    }
}