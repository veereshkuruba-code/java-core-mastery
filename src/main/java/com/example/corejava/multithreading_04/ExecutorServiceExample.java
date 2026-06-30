package com.example.corejava.multithreading_04;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * =========================================================
 * Topic: ExecutorService Example
 * =========================================================
 *
 * 1. Definition
 * ExecutorService is a framework provided by java.util.concurrent
 * package that manages a pool of worker threads.
 *
 * Instead of creating and destroying threads manually,
 * tasks are submitted to the ExecutorService, which
 * executes them using available threads.
 *
 * 2. Real-world Example
 * Imagine a food delivery company.
 *
 * Customers place orders (Tasks).
 * Delivery executives (Threads) execute orders.
 * Manager (ExecutorService) assigns orders to available executives.
 *
 * The manager does not hire a new executive for every order.
 * Existing executives from the pool handle the work.
 *
 * 3. Important Notes
 * - Introduced in Java 5.
 * - Part of java.util.concurrent package.
 * - Reuses threads through Thread Pool.
 * - Improves performance.
 * - Reduces thread creation overhead.
 * - Supports Runnable and Callable tasks.
 * - Must be shutdown after use.
 *
 * Common Factory Methods:
 *
 * Executors.newFixedThreadPool(n)
 * Executors.newCachedThreadPool()
 * Executors.newSingleThreadExecutor()
 * Executors.newScheduledThreadPool(n)
 *
 * 4. Interview Questions
 *
 * Q1: Why use ExecutorService instead of creating threads manually?
 * Answer:
 * Thread creation is expensive. ExecutorService
 * reuses threads and improves performance.
 *
 * Q2: What is Thread Pool?
 * Answer:
 * A collection of reusable worker threads.
 *
 * Q3: Difference between execute() and submit()?
 * Answer:
 * execute():
 * - Accepts Runnable
 * - No return value
 *
 * submit():
 * - Accepts Runnable or Callable
 * - Returns Future object
 *
 * Q4: Why shutdown() is required?
 * Answer:
 * ExecutorService uses non-daemon threads.
 * JVM may not terminate until pool is shutdown.
 *
 * Q5: What happens if shutdown() is not called?
 * Answer:
 * Application may keep running.
 *
 * Q6: Difference between shutdown() and shutdownNow()?
 * Answer:
 * shutdown():
 * - Completes existing tasks
 * - Rejects new tasks
 *
 * shutdownNow():
 * - Attempts to stop running tasks immediately
 *
 * 5. Internal Working
 *
 * Step 1:
 * ExecutorService creates Thread Pool.
 *
 * Step 2:
 * Submitted tasks are placed in Task Queue.
 *
 * Step 3:
 * Worker threads pick tasks from queue.
 *
 * Step 4:
 * Execute task.
 *
 * Step 5:
 * Thread returns to pool for reuse.
 *
 * Flow:
 *
 * Task -> Queue -> Worker Thread -> Execute -> Reuse
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------------
 * ExecutorService
 *      |
 *      +---- Worker Thread 1
 *      +---- Worker Thread 2
 *      +---- Worker Thread 3
 *
 * Task Queue
 *      |
 *      +---- Task A
 *      +---- Task B
 *      +---- Task C
 * -----------------------------------------
 *
 * 7. Time Complexity
 *
 * Task Submission      -> O(1)
 * Fetch Next Task      -> O(1)
 * Thread Reuse         -> Efficient
 *
 * Major Benefit:
 * Avoids expensive thread creation.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * ExecutorService creates unlimited threads.
 *
 * False.
 * Depends on implementation.
 *
 * Trap 2:
 * execute() returns Future.
 *
 * False.
 *
 * Trap 3:
 * shutdown() stops all tasks immediately.
 *
 * False.
 *
 * Trap 4:
 * submit() only works with Callable.
 *
 * False.
 * Works with Runnable too.
 *
 * 9. Code Example
 * Demonstrates:
 * - Fixed Thread Pool
 * - Runnable Task
 * - Callable Task
 * - Future Result
 * - Proper Shutdown
 *
 * 10. Output
 *
 * Runnable Task executed by: pool-1-thread-1
 * Runnable Task executed by: pool-1-thread-2
 * Callable Task executed by: pool-1-thread-1
 * Callable Result: 150
 *
 * =========================================================
 */
public class ExecutorServiceExample {

    public static void main(String[] args)
            throws ExecutionException, InterruptedException {

        ExecutorService executorService =
                Executors.newFixedThreadPool(2);

        Runnable task1 = () -> {System.out.println(
                "Runnable Task executed by: "
                        + Thread.currentThread().getName());
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }

        };

        Runnable task2 = () -> System.out.println(
                "Runnable Task executed by: "
                        + Thread.currentThread().getName());

        executorService.execute(task1);
        executorService.execute(task2);

        Callable<Integer> callableTask = () -> {

            System.out.println(
                    "Callable Task executed by: "
                            + Thread.currentThread().getName());

            List<Integer> numbers =
                    Arrays.asList(10, 20, 30, 40, 50);

            return numbers.stream()
                    .mapToInt(Integer::intValue)
                    .sum();
        };

        Future<Integer> future =
                executorService.submit(callableTask);

        Integer result = future.get();

        System.out.println("Callable Result: " + result);

        executorService.shutdown();
    }
}