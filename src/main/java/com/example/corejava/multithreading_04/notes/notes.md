# Multithreading Notes

## What is Multithreading?

Multithreading is the process of executing multiple threads concurrently within a single process.

Benefits:

* Better CPU utilization
* Improved responsiveness
* Parallel task execution
* Resource sharing

---

# Process vs Thread

| Process                    | Thread                  |
| -------------------------- | ----------------------- |
| Independent execution unit | Smallest execution unit |
| Has separate memory        | Shares process memory   |
| Heavyweight                | Lightweight             |
| Expensive creation         | Cheap creation          |

---

# Ways to Create Thread

### 1. Extending Thread Class

```java
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread Running");
    }
}
```

### 2. Implementing Runnable

```java
class MyTask implements Runnable {
    public void run() {
        System.out.println("Task Running");
    }
}
```

Preferred: Runnable

---

# Thread Lifecycle

NEW

↓

RUNNABLE

↓

RUNNING

↓

BLOCKED / WAITING / TIMED_WAITING

↓

TERMINATED

---

# Synchronization

Used to prevent race conditions.

```java
synchronized void increment() {
    counter++;
}
```

Ensures only one thread enters critical section at a time.

---

# Race Condition

Occurs when multiple threads modify shared data simultaneously causing inconsistent results.

Solution:

* synchronized
* ReentrantLock
* Atomic Classes

---

# Deadlock

Occurs when two or more threads wait forever for each other's resources.

Prevention:

* Consistent lock ordering
* Lock timeout
* Avoid nested locks

---

# volatile Keyword

Guarantees visibility of variable changes across threads.

```java
private volatile boolean running = true;
```

Does NOT provide atomicity.

---

# AtomicInteger

Provides lock-free thread-safe operations using CAS.

```java
AtomicInteger counter = new AtomicInteger();
counter.incrementAndGet();
```

---

# ExecutorService

Manages thread pools efficiently.

```java
ExecutorService executor =
        Executors.newFixedThreadPool(5);
```

Important methods:

* submit()
* execute()
* shutdown()

---

# Callable vs Runnable

Runnable:

* No return value
* Cannot throw checked exception

Callable:

* Returns value
* Can throw checked exception

---

# Future

Represents result of asynchronous computation.

```java
Future<Integer> future =
        executor.submit(task);
```

---

# CompletableFuture

Java 8 asynchronous programming API.

Features:

* Chaining
* Non-blocking execution
* Exception handling

---

# wait(), notify(), notifyAll()

Used for inter-thread communication.

Rules:

* Must be inside synchronized block
* Belongs to Object class

---

# Producer Consumer Problem

Classic synchronization problem.

Approaches:

* wait()/notify()
* BlockingQueue

---

# CountDownLatch

Allows threads to wait until a count reaches zero.

One-time use.

---

# Semaphore

Controls access to limited resources using permits.

Example:

* Database connection pool
* Parking slots

---

# ReentrantLock

Alternative to synchronized.

Advantages:

* tryLock()
* Fair lock
* lockInterruptibly()

---

# ThreadLocal

Provides thread-specific storage.

Each thread gets its own copy of variable.

Used heavily in:

* Spring Security
* Transactions
* Logging Context

---

# join()

Makes current thread wait for another thread to finish.

```java
thread.join();
```

---

# interrupt()

Graceful way to stop a thread.

```java
thread.interrupt();
```

Never use Thread.stop().

---

# BlockingQueue

Thread-safe queue for Producer Consumer scenarios.

Methods:

* put()
* take()
* offer()
* poll()

Used internally by ThreadPoolExecutor.

---

# ConcurrentHashMap

Thread-safe Map implementation.

Java 7:

* Segment locking

Java 8:

* CAS + Bucket level synchronization

Advantages:

* High concurrency
* Better performance than Hashtable
