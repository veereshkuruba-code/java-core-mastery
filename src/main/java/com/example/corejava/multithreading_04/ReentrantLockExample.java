package com.example.corejava.multithreading_04;

import java.util.concurrent.locks.ReentrantLock;

/**
 * =========================================================
 * Topic: ReentrantLock Example
 * =========================================================
 *
 * 1. Definition
 *
 * ReentrantLock is an explicit locking mechanism provided
 * in java.util.concurrent.locks package.
 *
 * It provides the same basic behavior as synchronized
 * but offers additional features and flexibility.
 *
 * The term "Reentrant" means a thread holding the lock
 * can acquire it again without getting blocked.
 *
 * 2. Real-world Example
 *
 * Imagine a meeting room with a lock.
 *
 * A person enters and locks the room.
 *
 * The same person can re-enter the room multiple times.
 *
 * Other people must wait until the lock is released.
 *
 * Meeting Room = Shared Resource
 * Lock = ReentrantLock
 * People = Threads
 *
 * 3. Important Notes
 *
 * - Part of java.util.concurrent.locks package.
 * - Alternative to synchronized keyword.
 * - Supports fairness policy.
 * - Supports tryLock().
 * - Supports lockInterruptibly().
 * - Must manually release lock using unlock().
 *
 * Important Methods:
 *
 * lock()
 * unlock()
 * tryLock()
 * lockInterruptibly()
 * isLocked()
 *
 * Constructor:
 *
 * ReentrantLock lock = new ReentrantLock();
 *
 * Fair Lock:
 *
 * ReentrantLock lock = new ReentrantLock(true);
 *
 * 4. Interview Questions
 *
 * Q1: What is ReentrantLock?
 *
 * Answer:
 * A flexible locking mechanism that provides
 * more features than synchronized.
 *
 * Q2: Why is it called ReentrantLock?
 *
 * Answer:
 * A thread already holding the lock can
 * acquire it again.
 *
 * Q3: Difference between synchronized and ReentrantLock?
 *
 * Answer:
 *
 * synchronized:
 * - Implicit locking
 * - Automatic release
 * - Simpler syntax
 *
 * ReentrantLock:
 * - Explicit locking
 * - Manual unlock
 * - tryLock()
 * - Fairness support
 * - Interruptible lock acquisition
 *
 * Q4: Why unlock() inside finally block?
 *
 * Answer:
 * To ensure lock is always released even if
 * an exception occurs.
 *
 * Q5: What happens if unlock() is forgotten?
 *
 * Answer:
 * Other threads may remain blocked forever.
 *
 * Q6: What is Fair Lock?
 *
 * Answer:
 * Threads acquire lock in FIFO order.
 *
 * 5. Internal Working
 *
 * Thread-1 lock()
 *
 * Lock Owner = Thread-1
 *
 * Thread-2 lock()
 *
 * Waiting...
 *
 * Thread-1 unlock()
 *
 * Lock transferred to Thread-2
 *
 * Flow:
 *
 * Thread
 *    |
 * lock()
 *    |
 * Critical Section
 *    |
 * unlock()
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 *
 * ReentrantLock
 *      |
 *      +---- Owner Thread
 *      +---- Waiting Queue
 *
 * Thread-1 (Owner)
 *
 * Thread-2 (Waiting)
 * Thread-3 (Waiting)
 *
 * --------------------------------------
 *
 * 7. Time Complexity
 *
 * lock()          -> O(1)
 * unlock()        -> O(1)
 * tryLock()       -> O(1)
 *
 * Actual waiting time depends on contention.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * ReentrantLock automatically releases lock.
 *
 * False.
 *
 * unlock() must be called manually.
 *
 * Trap 2:
 * synchronized and ReentrantLock are identical.
 *
 * False.
 *
 * ReentrantLock offers additional features.
 *
 * Trap 3:
 * Fair locks always provide better performance.
 *
 * False.
 *
 * Fairness may reduce throughput.
 *
 * Trap 4:
 * ReentrantLock is not thread-safe.
 *
 * False.
 *
 * It is designed for thread synchronization.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - ReentrantLock
 * - lock()
 * - unlock()
 * - Critical Section
 *
 * 10. Output
 *
 * Worker-1 acquired lock
 * Counter = 1
 *
 * Worker-2 acquired lock
 * Counter = 2
 *
 * Worker-3 acquired lock
 * Counter = 3
 *
 * Final Counter = 3
 *
 * =========================================================
 */
public class ReentrantLockExample {

    private static int counter = 0;

    private static final ReentrantLock LOCK =
            new ReentrantLock();

    public static void main(String[] args)
            throws InterruptedException {

        Runnable task = () -> {

            LOCK.lock();

            try {

                System.out.println(
                        Thread.currentThread().getName()
                                + " acquired lock");

                counter++;

                System.out.println(
                        "Counter = " + counter);

            } finally {

                LOCK.unlock();
            }
        };

        Thread t1 = new Thread(task, "Worker-1");
        Thread t2 = new Thread(task, "Worker-2");
        Thread t3 = new Thread(task, "Worker-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nFinal Counter = " + counter);
    }
}