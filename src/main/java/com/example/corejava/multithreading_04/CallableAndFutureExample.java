package com.example.corejava.multithreading_04;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * =========================================================
 * Topic: Callable And Future Example
 * =========================================================
 *
 * 1. Definition
 *
 * Callable and Future are part of the java.util.concurrent package.
 *
 * Callable:
 * - Similar to Runnable
 * - Can return a result
 * - Can throw checked exceptions
 *
 * Future:
 * - Represents the result of an asynchronous computation
 * - Used to retrieve the result returned by Callable
 *
 * 2. Real-world Example
 *
 * Imagine you order food online.
 *
 * Callable Task:
 * Restaurant preparing food.
 *
 * Future:
 * Order tracking token.
 *
 * You continue doing your work and later check
 * the order status using the tracking token.
 *
 * 3. Important Notes
 *
 * Runnable:
 * - No return value
 * - Cannot throw checked exception
 *
 * Callable:
 * - Returns value
 * - Can throw checked exception
 *
 * Future Features:
 * - get()
 * - isDone()
 * - cancel()
 * - isCancelled()
 *
 * 4. Interview Questions
 *
 * Q1: Difference between Runnable and Callable?
 *
 * Runnable:
 * - void run()
 * - No return value
 *
 * Callable:
 * - V call()
 * - Returns result
 *
 * Q2: What does Future represent?
 *
 * Answer:
 * Future represents the result of an asynchronous task.
 *
 * Q3: Is Future.get() blocking?
 *
 * Answer:
 * Yes.
 *
 * Calling get() blocks until computation completes.
 *
 * Q4: Can Callable throw checked exceptions?
 *
 * Answer:
 * Yes.
 *
 * Q5: Which method submits Callable to ExecutorService?
 *
 * Answer:
 * submit()
 *
 * 5. Internal Working
 *
 * Step 1:
 * Callable submitted to ExecutorService.
 *
 * Step 2:
 * Executor assigns task to worker thread.
 *
 * Step 3:
 * Future object returned immediately.
 *
 * Step 4:
 * Task executes asynchronously.
 *
 * Step 5:
 * Result stored inside Future.
 *
 * Step 6:
 * get() retrieves result.
 *
 * Flow:
 *
 * Callable
 *    |
 * submit()
 *    |
 * ExecutorService
 *    |
 * Worker Thread
 *    |
 * Result
 *    |
 * Future
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 * ExecutorService
 *
 * Callable Task
 *
 * Future Object
 *      |
 *      +---- Result (Stored Later)
 *
 * Worker Thread
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Task Submission    -> O(1)
 * Future Retrieval   -> O(1)
 * get() Wait Time    -> Depends on task execution
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Runnable and Callable are same.
 *
 * False.
 *
 * Trap 2:
 * Future.get() is non-blocking.
 *
 * False.
 *
 * Trap 3:
 * Future immediately contains result.
 *
 * False.
 *
 * Trap 4:
 * Callable executes automatically.
 *
 * False.
 *
 * It must be executed by an ExecutorService.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Callable
 * - Future
 * - isDone()
 * - get()
 *
 * 10. Output
 *
 * Task Started...
 * Main Thread Working...
 * Task Completed...
 * Is Task Done? true
 * Result = 100
 *
 * =========================================================
 */
public class CallableAndFutureExample {

    public static void main(String[] args)
            throws ExecutionException, InterruptedException {

        ExecutorService executorService =
                Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {

            System.out.println("Task Started...");

            Thread.sleep(3000);

            System.out.println("Task Completed...");

            return 100;
        };

        Future<Integer> future = executorService.submit(task);

        System.out.println("Main Thread Working...");

        Integer result = future.get();

        System.out.println("Is Task Done? " + future.isDone());

        System.out.println("Result = " + result);

        executorService.shutdown();
    }
}