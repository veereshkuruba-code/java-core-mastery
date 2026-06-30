package com.example.corejava.multithreading_04;

import com.example.corejava.multithreading_04.helper.MyTask;

/**
 * =========================================================
 * Topic: Runnable Interface
 * =========================================================
 *
 * 1. Definition
 *
 * Runnable is a functional interface used
 * to define a task that can be executed
 * by a thread.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Food Delivery Application
 *
 * Task 1 -> Assign Delivery Partner
 * Task 2 -> Send Notification
 * Task 3 -> Update Tracking Status
 *
 * Each task can run in separate thread.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Runnable is present in:
 *
 * java.lang
 *
 * 2. Contains only one method:
 *
 * run()
 *
 * 3. Functional Interface.
 *
 * 4. Preferred over Thread class.
 *
 * =========================================================
 *
 * Why Runnable Preferred?
 *
 * Java supports:
 *
 * Single Inheritance
 *
 * If class extends Thread:
 *
 * class MyTask extends Thread
 *
 * then it cannot extend another class.
 *
 * ---------------------------------------------------------
 *
 * Using Runnable:
 *
 * class MyTask
 *      extends Employee
 *      implements Runnable
 *
 * possible.
 *
 * Better design.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between
 * Thread and Runnable?
 *
 * Thread:
 * - Defines Thread
 * - Inheritance based
 *
 * Runnable:
 * - Defines Task
 * - Composition based
 *
 * ---------------------------------------------------------
 *
 * Q2. Which is preferred?
 *
 * Answer:
 * Runnable
 *
 * ---------------------------------------------------------
 *
 * Q3. Why Runnable preferred?
 *
 * Answer:
 * Avoids inheritance limitation.
 *
 * ---------------------------------------------------------
 *
 * Q4. Is Runnable Functional Interface?
 *
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Step 1:
 *
 * Create Runnable Task
 *
 * ---------------------------------------------------------
 *
 * Step 2:
 *
 * Pass Runnable to Thread
 *
 * Thread thread =
 *      new Thread(task);
 *
 * ---------------------------------------------------------
 *
 * Step 3:
 *
 * thread.start()
 *
 * ---------------------------------------------------------
 *
 * JVM creates new thread
 * and executes:
 *
 * task.run()
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Main Thread
 *
 *     |
 *     ▼
 *
 * Runnable Task
 *
 *     |
 *     ▼
 *
 * Thread Object
 *
 *     |
 *     ▼
 *
 * New JVM Thread
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Not Applicable
 *
 * OS Scheduler controlled.
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Can Runnable start thread?
 *
 * Answer:
 * No.
 *
 * Runnable only defines task.
 *
 * Thread starts execution.
 *
 * ---------------------------------------------------------
 *
 * Q2. Can Runnable return value?
 *
 * Answer:
 * No.
 *
 * Use Callable.
 *
 * ---------------------------------------------------------
 *
 * Q3. Can Runnable be implemented
 * using Lambda?
 *
 * Answer:
 * Yes.
 *
 * Because it is a Functional Interface.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Runnable
 * - Thread
 * - start()
 *
 * =========================================================
 *
 * 10. Output
 *
 * Main Thread : main
 *
 * Runnable Task Running :
 * Thread-0
 *
 * =========================================================
 */

public class RunnableExample {

    public static void main(String[] args) {

        System.out.println(
                "Main Thread : "
                        + Thread.currentThread().getName()
        );

        MyTask task = new MyTask();

        Thread thread =
                new Thread(task);

        thread.start();

        Runnable runnableTask = ()->{
            System.out.println("by lambda");
            System.out.println("thread "+ Thread.currentThread().getName());
        };

        Thread thread1= new Thread(runnableTask);

        thread1.start();
    }
}

