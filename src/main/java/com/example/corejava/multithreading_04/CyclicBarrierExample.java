package com.example.corejava.multithreading_04;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

/**
 * =========================================================
 * Topic: CyclicBarrier Example
 * =========================================================
 *
 * 1. Definition
 *
 * CyclicBarrier is a synchronization utility introduced
 * in Java 5 under java.util.concurrent package.
 *
 * It allows a group of threads to wait for each other
 * until all threads reach a common barrier point.
 *
 * Once all threads arrive, the barrier is released and
 * all waiting threads continue execution.
 *
 * Unlike CountDownLatch, CyclicBarrier can be reused.
 *
 * 2. Real-world Example
 *
 * Consider a relay race.
 *
 * Each runner reaches a checkpoint and waits.
 *
 * Only when all runners reach the checkpoint,
 * the race continues.
 *
 * Threads = Runners
 * Barrier = Checkpoint
 *
 * 3. Important Notes
 *
 * - Part of java.util.concurrent package.
 * - Reusable synchronization utility.
 * - Useful when multiple threads must wait
 *   for each other.
 * - Supports barrier action.
 * - Automatically resets after release.
 *
 * Important Methods:
 *
 * await()
 * getNumberWaiting()
 * getParties()
 * reset()
 * isBroken()
 *
 * Constructor:
 *
 * CyclicBarrier barrier =
 *      new CyclicBarrier(parties);
 *
 * With Barrier Action:
 *
 * CyclicBarrier barrier =
 *      new CyclicBarrier(parties, action);
 *
 * 4. Interview Questions
 *
 * Q1: What is CyclicBarrier?
 *
 * Answer:
 * A synchronization utility where threads wait
 * for each other at a common barrier point.
 *
 * Q2: Why is it called CyclicBarrier?
 *
 * Answer:
 * Because it automatically resets and can be reused.
 *
 * Q3: Difference between CountDownLatch and CyclicBarrier?
 *
 * Answer:
 *
 * CountDownLatch:
 * - One-time use
 * - Counter decreases to zero
 *
 * CyclicBarrier:
 * - Reusable
 * - Threads wait for each other
 *
 * Q4: What is Barrier Action?
 *
 * Answer:
 * A task executed once when all participating
 * threads reach the barrier.
 *
 * Q5: Can the barrier be reused?
 *
 * Answer:
 * Yes.
 *
 * Q6: Which exception can await() throw?
 *
 * Answer:
 *
 * - InterruptedException
 * - BrokenBarrierException
 *
 * 5. Internal Working
 *
 * Parties = 3
 *
 * Thread-1 arrives
 * Waiting...
 *
 * Thread-2 arrives
 * Waiting...
 *
 * Thread-3 arrives
 *
 * Barrier reached.
 *
 * Barrier Action Executes.
 *
 * All threads released.
 *
 * Barrier resets automatically.
 *
 * Flow:
 *
 * Thread-1 ----|
 * Thread-2 ----|--> Barrier --> Continue
 * Thread-3 ----|
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ---------------------------------------
 *
 * CyclicBarrier
 *      parties = 3
 *      waiting = 0
 *
 * Thread-1
 * Thread-2
 * Thread-3
 *
 * ---------------------------------------
 *
 * After Arrival:
 *
 * waiting = 3
 *
 * Barrier Action Executes
 *
 * waiting = 0
 *
 * Barrier Reset
 *
 * ---------------------------------------
 *
 * 7. Time Complexity
 *
 * await()               -> O(1)
 * getNumberWaiting()    -> O(1)
 * reset()               -> O(1)
 *
 * Synchronization overhead depends on
 * thread scheduling.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * CyclicBarrier and CountDownLatch are identical.
 *
 * False.
 *
 * Trap 2:
 * CyclicBarrier cannot be reused.
 *
 * False.
 *
 * Trap 3:
 * Barrier action executes multiple times
 * for the same cycle.
 *
 * False.
 *
 * Executes once per barrier cycle.
 *
 * Trap 4:
 * await() decreases a counter.
 *
 * False.
 *
 * It makes threads wait until all parties arrive.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - CyclicBarrier
 * - Barrier Action
 * - await()
 * - Thread Coordination
 *
 * 10. Output
 *
 * Worker-1 reached barrier
 * Worker-2 reached barrier
 * Worker-3 reached barrier
 *
 * All workers arrived.
 * Processing next phase...
 *
 * Worker-3 crossed barrier
 * Worker-1 crossed barrier
 * Worker-2 crossed barrier
 *
 * =========================================================
 */
public class CyclicBarrierExample {

    public static void main(String[] args) {

        CyclicBarrier barrier = new CyclicBarrier(
                3,
                () -> {
                    System.out.println("\nAll workers arrived.");
                    System.out.println("Processing next phase...\n");
                }
        );

        Runnable task = () -> {

            try {

                System.out.println(
                        Thread.currentThread().getName()
                                + " reached barrier");

                Thread.sleep(2000);

                barrier.await();

                System.out.println(
                        Thread.currentThread().getName()
                                + " crossed barrier");

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            } catch (BrokenBarrierException e) {

                System.out.println(
                        "Barrier Broken : " + e.getMessage());
            }
        };

        new Thread(task, "Worker-1").start();
        new Thread(task, "Worker-2").start();
        new Thread(task, "Worker-3").start();
    }
}