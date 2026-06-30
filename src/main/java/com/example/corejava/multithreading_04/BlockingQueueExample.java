package com.example.corejava.multithreading_04;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * =========================================================
 * Topic: BlockingQueue Example
 * =========================================================
 *
 * 1. Definition
 *
 * BlockingQueue is a thread-safe queue provided in
 * java.util.concurrent package.
 *
 * It is designed specifically for Producer-Consumer
 * scenarios.
 *
 * A producer inserts elements into the queue and
 * a consumer removes elements from the queue.
 *
 * If queue is full:
 * Producer waits.
 *
 * If queue is empty:
 * Consumer waits.
 *
 * 2. Real-world Example
 *
 * Consider a Restaurant.
 *
 * Chef prepares food.
 * Waiter serves food.
 *
 * Food Counter = BlockingQueue
 * Chef = Producer
 * Waiter = Consumer
 *
 * If counter is full:
 * Chef waits.
 *
 * If counter is empty:
 * Waiter waits.
 *
 * 3. Important Notes
 *
 * - Thread-safe.
 * - No explicit synchronization required.
 * - Used heavily in concurrent applications.
 * - Internal component of ThreadPoolExecutor.
 * - Supports Producer-Consumer pattern.
 *
 * Common Implementations:
 *
 * ArrayBlockingQueue
 * LinkedBlockingQueue
 * PriorityBlockingQueue
 * DelayQueue
 * SynchronousQueue
 *
 * Important Methods:
 *
 * put()
 * take()
 * offer()
 * poll()
 * peek()
 *
 * 4. Interview Questions
 *
 * Q1: What is BlockingQueue?
 *
 * Answer:
 * A thread-safe queue that blocks producers
 * or consumers when required.
 *
 * Q2: Difference between Queue and BlockingQueue?
 *
 * Answer:
 *
 * Queue:
 * - Not necessarily thread-safe
 * - Does not block
 *
 * BlockingQueue:
 * - Thread-safe
 * - Supports blocking operations
 *
 * Q3: What happens when queue is full?
 *
 * Answer:
 * put() blocks until space becomes available.
 *
 * Q4: What happens when queue is empty?
 *
 * Answer:
 * take() blocks until an element is available.
 *
 * Q5: Where is BlockingQueue used internally?
 *
 * Answer:
 * ThreadPoolExecutor.
 *
 * 5. Internal Working
 *
 * Producer
 *      |
 *      +---- put()
 *                 |
 *                 v
 *          BlockingQueue
 *                 |
 *                 v
 *             take()
 *                 |
 * Consumer
 *
 * Queue Full
 *      |
 * Producer Waits
 *
 * Queue Empty
 *      |
 * Consumer Waits
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ---------------------------------------
 *
 * ArrayBlockingQueue
 *
 * [Task-1]
 * [Task-2]
 * [Task-3]
 *
 * Producer Thread
 * Consumer Thread
 *
 * ---------------------------------------
 *
 * 7. Time Complexity
 *
 * put()        -> O(1)
 * take()       -> O(1)
 * offer()      -> O(1)
 * poll()       -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * BlockingQueue requires synchronized block.
 *
 * False.
 *
 * It is already thread-safe.
 *
 * Trap 2:
 * take() returns null if queue is empty.
 *
 * False.
 *
 * It blocks.
 *
 * Trap 3:
 * put() throws exception when queue is full.
 *
 * False.
 *
 * It waits until space becomes available.
 *
 * Trap 4:
 * BlockingQueue is only used in Producer-Consumer.
 *
 * False.
 *
 * It is heavily used by Executor Framework.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - BlockingQueue
 * - Producer
 * - Consumer
 * - put()
 * - take()
 *
 * 10. Output
 *
 * Produced : 1
 * Produced : 2
 * Produced : 3
 *
 * Consumed : 1
 * Consumed : 2
 * Consumed : 3
 *
 * =========================================================
 */
public class BlockingQueueExample {

    private static final BlockingQueue<Integer> QUEUE =
            new ArrayBlockingQueue<>(3);

    public static void main(String[] args) {

        Thread producer = new Thread(() -> {

            try {

                for (int i = 1; i <= 5; i++) {

                    QUEUE.put(i);

                    System.out.println(
                            "Produced : " + i);

                    Thread.sleep(500);
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        }, "Producer");

        Thread consumer = new Thread(() -> {

            try {

                for (int i = 1; i <= 5; i++) {

                    Integer item = QUEUE.take();

                    System.out.println(
                            "Consumed : " + item);

                    Thread.sleep(1000);
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        }, "Consumer");

        producer.start();
        consumer.start();
    }
}