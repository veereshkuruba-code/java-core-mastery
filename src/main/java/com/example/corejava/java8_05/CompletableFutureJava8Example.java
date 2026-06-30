package com.example.corejava.java8_05;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * =========================================================
 * Topic: CompletableFuture Java 8 Example
 * =========================================================
 *
 * 1. Definition
 *
 * CompletableFuture is an advanced implementation
 * of Future introduced in Java 8.
 *
 * It supports:
 *
 * - Asynchronous Programming
 * - Non-blocking Operations
 * - Task Chaining
 * - Combining Multiple Tasks
 * - Exception Handling
 *
 * CompletableFuture implements:
 *
 * Future
 * +
 * CompletionStage
 *
 * 2. Real-world Example
 *
 * E-Commerce Application
 *
 * Step 1:
 * Fetch User Details
 *
 * Step 2:
 * Fetch Orders
 *
 * Step 3:
 * Generate Dashboard
 *
 * Each step can execute asynchronously.
 *
 * CompletableFuture helps chain these
 * operations efficiently.
 *
 * 3. Important Notes
 *
 * Important Methods:
 *
 * supplyAsync()
 * runAsync()
 * thenApply()
 * thenAccept()
 * thenCombine()
 * exceptionally()
 * join()
 * get()
 *
 * 4. Interview Questions
 *
 * Q1: Why CompletableFuture?
 *
 * Answer:
 *
 * To overcome limitations of Future.
 *
 * Q2: Difference between Future and CompletableFuture?
 *
 * Answer:
 *
 * Future:
 * - Blocking
 * - Cannot chain tasks
 *
 * CompletableFuture:
 * - Non-blocking
 * - Supports chaining
 * - Supports callbacks
 *
 * Q3: Difference between thenApply()
 * and thenAccept()?
 *
 * Answer:
 *
 * thenApply():
 * - Returns transformed result
 *
 * thenAccept():
 * - Consumes result
 * - Returns void
 *
 * Q4: Difference between get() and join()?
 *
 * Answer:
 *
 * get():
 * - Checked Exceptions
 *
 * join():
 * - Unchecked Exceptions
 *
 * Q5: What does exceptionally() do?
 *
 * Answer:
 *
 * Handles exceptions in async pipelines.
 *
 * 5. Internal Working
 *
 * supplyAsync()
 *      |
 *      v
 * thenApply()
 *      |
 *      v
 * thenAccept()
 *      |
 *      v
 * Result
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 *
 * CompletableFuture
 *        |
 *        +---- Stage 1
 *        +---- Stage 2
 *        +---- Stage 3
 *
 * Worker Threads
 *
 * --------------------------------------
 *
 * 7. Time Complexity
 *
 * Creation            -> O(1)
 * Chaining            -> O(1)
 * Result Retrieval    -> O(1)
 *
 * Actual execution time depends
 * on business logic.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * CompletableFuture is same as Future.
 *
 * False.
 *
 * Trap 2:
 * thenApply() and thenAccept() are same.
 *
 * False.
 *
 * Trap 3:
 * join() throws checked exceptions.
 *
 * False.
 *
 * Trap 4:
 * CompletableFuture always creates
 * a new thread.
 *
 * False.
 *
 * Uses ForkJoinPool by default.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - supplyAsync()
 * - thenApply()
 * - thenAccept()
 * - thenCombine()
 * - exceptionally()
 *
 * 10. Output
 *
 * Fetching User...
 * Converting To Uppercase...
 * User : VEERESH
 *
 * Combined Result :
 * Java Spring
 *
 * =========================================================
 */
public class CompletableFutureJava8Example {

    public static void main(String[] args)
            throws ExecutionException, InterruptedException {

        CompletableFuture<Void> userFuture =
                CompletableFuture
                        .supplyAsync(() -> {

                            System.out.println(
                                    "Fetching User...");

                            return "veeresh";
                        })
                        .thenApply(user -> {

                            System.out.println(
                                    "Converting To Uppercase...");

                            return user.toUpperCase();
                        })
                        .thenAccept(user ->
                                System.out.println(
                                        "User : " + user
                                ));

        userFuture.get();

        CompletableFuture<String> technologyFuture =
                CompletableFuture.supplyAsync(
                        () -> "Java"
                );

        CompletableFuture<String> frameworkFuture =
                CompletableFuture.supplyAsync(
                        () -> "Spring"
                );

        CompletableFuture<String> combinedFuture =
                technologyFuture.thenCombine(
                        frameworkFuture,
                        (technology, framework) ->
                                technology + " " + framework
                );

        System.out.println(
                "\nCombined Result :");

        System.out.println(
                combinedFuture.get()
        );

        CompletableFuture<String> exceptionFuture =
                CompletableFuture
                        .<String>supplyAsync(() -> {

                            throw new RuntimeException(
                                    "Something Went Wrong"
                            );
                        })
                        .exceptionally(
                                exception -> "Default Value"
                        );

        System.out.println(
                "\nException Handling Result : "
                        + exceptionFuture.get()
        );
    }
}