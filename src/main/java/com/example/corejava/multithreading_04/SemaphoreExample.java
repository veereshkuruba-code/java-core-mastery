package com.example.corejava.multithreading_04;

import java.util.concurrent.Semaphore;

/**
 * =========================================================
 * Topic: Semaphore Example
 * =========================================================
 *
 * 1. Definition
 *
 * Semaphore is a synchronization utility provided in
 * java.util.concurrent package.
 *
 * It controls access to a shared resource using permits.
 *
 * A thread must acquire a permit before accessing
 * the resource and release it after completion.
 *
 * 2. Real-world Example
 *
 * Consider a Parking Lot with 3 parking spaces.
 *
 * If 5 cars arrive:
 *
 * - First 3 cars get parking slots.
 * - Remaining 2 cars wait.
 * - When a car leaves, a waiting car gets the slot.
 *
 * Parking Slots = Permits
 * Cars = Threads
 * Semaphore = Parking Manager
 *
 * 3. Important Notes
 *
 * - Introduced in Java 5.
 * - Part of java.util.concurrent package.
 * - Controls concurrent access.
 * - Can be binary or counting semaphore.
 * - Thread-safe.
 *
 * Important Methods:
 *
 * acquire()
 * release()
 * tryAcquire()
 * availablePermits()
 *
 * Constructor:
 *
 * Semaphore semaphore = new Semaphore(3);
 *
 * 3 permits available.
 *
 * Binary Semaphore:
 *
 * Semaphore semaphore = new Semaphore(1);
 *
 * Similar to a lock.
 *
 * 4. Interview Questions
 *
 * Q1: What is Semaphore?
 *
 * Answer:
 * A synchronization utility that controls
 * access to shared resources using permits.
 *
 * Q2: Difference between Semaphore and Lock?
 *
 * Answer:
 *
 * Semaphore:
 * - Multiple permits
 * - Multiple threads can access resource
 *
 * Lock:
 * - Usually one thread at a time
 *
 * Q3: What is Binary Semaphore?
 *
 * Answer:
 *
 * Semaphore with only one permit.
 *
 * Example:
 *
 * Semaphore semaphore = new Semaphore(1);
 *
 * Q4: What happens if no permits are available?
 *
 * Answer:
 *
 * Calling thread blocks until a permit
 * becomes available.
 *
 * Q5: Is Semaphore thread-safe?
 *
 * Answer:
 * Yes.
 *
 * 5. Internal Working
 *
 * Initial Permits = 2
 *
 * Thread-1 acquire()
 * Permits = 1
 *
 * Thread-2 acquire()
 * Permits = 0
 *
 * Thread-3 acquire()
 * Waiting...
 *
 * Thread-1 release()
 *
 * Permits = 1
 *
 * Thread-3 proceeds.
 *
 * Flow:
 *
 * Thread
 *    |
 * acquire()
 *    |
 * Permit Available ?
 *    |
 * Yes -----------> Execute
 * No ------------> Wait
 *    |
 * release()
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 *
 * Semaphore
 *      permits = 2
 *
 * Worker-1
 * Worker-2
 * Worker-3 (Waiting)
 *
 * --------------------------------------
 *
 * After release:
 *
 * permits = 1
 *
 * Worker-3 acquires permit
 *
 * --------------------------------------
 *
 * 7. Time Complexity
 *
 * acquire()              -> O(1)
 * release()              -> O(1)
 * availablePermits()     -> O(1)
 *
 * Internal synchronization handled efficiently.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Semaphore allows unlimited threads.
 *
 * False.
 *
 * Controlled by permit count.
 *
 * Trap 2:
 * acquire() increases permits.
 *
 * False.
 *
 * acquire() decreases permits.
 *
 * Trap 3:
 * release() decreases permits.
 *
 * False.
 *
 * release() increases permits.
 *
 * Trap 4:
 * Semaphore and synchronized are same.
 *
 * False.
 *
 * Semaphore can allow multiple threads
 * simultaneously.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Semaphore
 * - acquire()
 * - release()
 * - Limited resource access
 *
 * 10. Output
 *
 * Worker-1 acquired permit
 * Worker-2 acquired permit
 *
 * Worker-1 released permit
 *
 * Worker-3 acquired permit
 *
 * Worker-2 released permit
 * Worker-3 released permit
 *
 * =========================================================
 */
public class SemaphoreExample {

    private static final Semaphore SEMAPHORE =
            new Semaphore(2);

    public static void main(String[] args) {

        Runnable task = () -> {

            try {

                SEMAPHORE.acquire();

                System.out.println(
                        Thread.currentThread().getName()
                                + " acquired permit");

                Thread.sleep(3000);

                System.out.println(
                        Thread.currentThread().getName()
                                + " released permit");

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            } finally {

                SEMAPHORE.release();
            }
        };

        new Thread(task, "Worker-1").start();
        new Thread(task, "Worker-2").start();
        new Thread(task, "Worker-3").start();
    }
}