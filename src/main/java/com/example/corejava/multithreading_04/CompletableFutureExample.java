package com.example.corejava.multithreading_04;

import java.util.concurrent.CompletableFuture;

/**
 * =========================================================
 * Topic: CompletableFuture Example
 * =========================================================
 *
 * 1. Definition
 *
 * CompletableFuture is an advanced implementation of Future
 * introduced in Java 8.
 *
 * It supports:
 * - Asynchronous programming
 * - Non-blocking execution
 * - Chaining multiple tasks
 * - Combining multiple tasks
 * - Exception handling
 *
 * CompletableFuture overcomes many limitations of Future.
 *
 * 2. Real-world Example
 *
 * Consider an E-Commerce Application.
 *
 * Step 1:
 * Fetch User Details
 *
 * Step 2:
 * Fetch Order Details
 *
 * Step 3:
 * Generate Invoice
 *
 * Instead of waiting for each task to complete,
 * CompletableFuture allows asynchronous execution
 * and chaining of tasks.
 *
 * 3. Important Notes
 *
 * Future Limitations:
 * - Cannot chain tasks
 * - No callback mechanism
 * - Blocking get()
 *
 * CompletableFuture Features:
 *
 * - supplyAsync()
 * - runAsync()
 * - thenApply()
 * - thenAccept()
 * - thenRun()
 * - thenCombine()
 * - exceptionally()
 * - join()
 *
 * CompletableFuture implements:
 *
 * Future
 * +
 * CompletionStage
 *
 * 4. Interview Questions
 *
 * Q1: Why was CompletableFuture introduced?
 *
 * Answer:
 * To overcome limitations of Future and support
 * asynchronous task composition.
 *
 * Q2: Difference between Future and CompletableFuture?
 *
 * Future:
 * - Basic asynchronous result
 * - Blocking
 *
 * CompletableFuture:
 * - Non-blocking
 * - Supports callbacks
 * - Supports chaining
 *
 * Q3: Difference between supplyAsync() and runAsync()?
 *
 * Answer:
 *
 * supplyAsync():
 * - Returns value
 *
 * runAsync():
 * - No return value
 *
 * Q4: Difference between get() and join()?
 *
 * Answer:
 *
 * get():
 * - Throws checked exceptions
 *
 * join():
 * - Throws unchecked exceptions
 *
 * Q5: Is CompletableFuture thread-safe?
 *
 * Answer:
 * Yes.
 *
 * 5. Internal Working
 *
 * Step 1:
 * Task submitted asynchronously.
 *
 * Step 2:
 * Worker thread executes task.
 *
 * Step 3:
 * Result stored internally.
 *
 * Step 4:
 * Dependent stages get triggered automatically.
 *
 * Flow:
 *
 * Task A
 *   |
 * thenApply()
 *   |
 * Task B
 *   |
 * thenApply()
 *   |
 * Task C
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 * CompletableFuture
 *        |
 *        +---- Stage 1
 *        |
 *        +---- Stage 2
 *        |
 *        +---- Stage 3
 *
 * Worker Threads
 * --------------------------------------
 *
 * 7. Time Complexity
 *
 * Task Creation      -> O(1)
 * Callback Register  -> O(1)
 * Result Retrieval   -> O(1)
 *
 * Actual execution time depends on task logic.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * CompletableFuture is same as Future.
 *
 * False.
 *
 * CompletableFuture provides additional features.
 *
 * Trap 2:
 * join() and get() are identical.
 *
 * False.
 *
 * Exception handling differs.
 *
 * Trap 3:
 * supplyAsync() does not return value.
 *
 * False.
 *
 * Trap 4:
 * CompletableFuture always creates new threads.
 *
 * False.
 *
 * By default it uses ForkJoinPool.commonPool().
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - supplyAsync()
 * - thenApply()
 * - thenAccept()
 * - join()
 *
 * 10. Output
 *
 * Fetching User...
 * Processing User Data...
 * Final Result : USER-101
 *
 * =========================================================
 */
public class CompletableFutureExample {

    public static void main(String[] args) {

        CompletableFuture<Void> future =
                CompletableFuture
                        .supplyAsync(() -> {

                            System.out.println("Fetching User...");

                            return "user-101";
                        })
                        .thenApply(user -> {

                            System.out.println("Processing User Data...");

                            return user.toUpperCase();
                        })
                        .thenAccept(result ->
                                System.out.println("Final Result : " + result)
                        );

        future.join();
    }
}