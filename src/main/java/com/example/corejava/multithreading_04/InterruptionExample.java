package com.example.corejava.multithreading_04;

/**
 * =========================================================
 * Topic: Thread Interruption Example
 * =========================================================
 *
 * 1. Definition
 *
 * Thread interruption is a cooperative mechanism used
 * to signal a thread that it should stop its current work.
 *
 * Java does not forcefully stop a thread.
 *
 * Instead, one thread requests interruption and the
 * target thread decides how to respond.
 *
 * Important Methods:
 *
 * interrupt()
 * isInterrupted()
 * interrupted()
 *
 * 2. Real-world Example
 *
 * Imagine an employee working on a task.
 *
 * Manager informs:
 * "Stop current work and attend an urgent meeting."
 *
 * Employee can:
 * - Stop immediately
 * - Complete current work and stop
 *
 * Manager = Calling Thread
 * Employee = Worker Thread
 * Interrupt Signal = interrupt()
 *
 * 3. Important Notes
 *
 * - interrupt() does NOT stop a thread immediately.
 * - It sets the interruption flag.
 * - Thread must check interruption status.
 * - Blocking methods like sleep(), wait(), join()
 *   throw InterruptedException.
 * - Recommended way to stop threads gracefully.
 *
 * Important Methods:
 *
 * thread.interrupt()
 *
 * thread.isInterrupted()
 *
 * Thread.interrupted()
 *
 * 4. Interview Questions
 *
 * Q1: What does interrupt() do?
 *
 * Answer:
 * It sends an interruption request by setting
 * the thread's interrupt flag.
 *
 * Q2: Does interrupt() kill a thread?
 *
 * Answer:
 * No.
 *
 * It only requests interruption.
 *
 * Q3: What happens if a sleeping thread is interrupted?
 *
 * Answer:
 * InterruptedException is thrown.
 *
 * Q4: Difference between isInterrupted()
 * and interrupted()?
 *
 * Answer:
 *
 * isInterrupted()
 * - Checks interrupt flag
 * - Does NOT clear flag
 *
 * interrupted()
 * - Static method
 * - Checks interrupt flag
 * - Clears flag
 *
 * Q5: Why is interruption preferred over stop()?
 *
 * Answer:
 * stop() is unsafe and deprecated.
 *
 * Interruption provides graceful thread termination.
 *
 * 5. Internal Working
 *
 * Thread Running
 *      |
 * interrupt()
 *      |
 * Interrupt Flag = true
 *      |
 * Thread Checks Flag
 *      |
 * Cleanup
 *      |
 * Exit
 *
 * If Thread is Sleeping:
 *
 * sleep()
 *      |
 * interrupt()
 *      |
 * InterruptedException
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ---------------------------------------
 *
 * Worker Thread
 *
 * Interrupt Flag = false
 *
 * ---------------------------------------
 *
 * interrupt()
 *
 * ---------------------------------------
 *
 * Worker Thread
 *
 * Interrupt Flag = true
 *
 * ---------------------------------------
 *
 * 7. Time Complexity
 *
 * interrupt()          -> O(1)
 * isInterrupted()      -> O(1)
 * interrupted()        -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * interrupt() immediately stops a thread.
 *
 * False.
 *
 * Trap 2:
 * stop() should be used instead.
 *
 * False.
 *
 * stop() is deprecated.
 *
 * Trap 3:
 * isInterrupted() clears the flag.
 *
 * False.
 *
 * Trap 4:
 * InterruptedException occurs only with sleep().
 *
 * False.
 *
 * wait() and join() can also throw it.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - interrupt()
 * - InterruptedException
 * - Graceful thread termination
 *
 * 10. Output
 *
 * Worker Started
 * Working...
 * Working...
 * Working...
 *
 * Main Thread Sending Interrupt Signal
 *
 * Interruption Detected
 * Worker Stopped Gracefully
 *
 * =========================================================
 */
public class InterruptionExample {

    public static void main(String[] args)
            throws InterruptedException {

        Thread worker = new Thread(() -> {

            System.out.println("Worker Started");

            try {

                while (!Thread.currentThread().isInterrupted()) {

                    System.out.println("Working...");

                    Thread.sleep(1000);
                }

            } catch (InterruptedException e) {

                System.out.println("\nInterruption Detected");

                Thread.currentThread().interrupt();
            }

            System.out.println("Worker Stopped Gracefully");
        });

        worker.start();

        Thread.sleep(3000);

        System.out.println(
                "\nMain Thread Sending Interrupt Signal");

        worker.interrupt();
    }
}