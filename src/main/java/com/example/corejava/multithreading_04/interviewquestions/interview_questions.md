# Multithreading Interview Questions

## Basic

### 1. What is a Thread?

A thread is the smallest unit of execution within a process.

---

### 2. Difference between Process and Thread?

Process has separate memory.
Threads share process memory.

---

### 3. How many ways can you create a Thread?

* Extending Thread
* Implementing Runnable

Preferred: Runnable

---

### 4. What is Thread Lifecycle?

NEW → RUNNABLE → RUNNING → BLOCKED/WAITING → TERMINATED

---

### 5. Difference between start() and run()?

start():

* Creates new thread

run():

* Executes in current thread

---

## Synchronization

### 6. What is Synchronization?

Mechanism to control access to shared resources.

---

### 7. What is Race Condition?

Multiple threads updating shared data simultaneously causing inconsistent results.

---

### 8. What is Critical Section?

Code that accesses shared mutable data.

---

### 9. What is Deadlock?

Two or more threads waiting indefinitely for each other.

---

### 10. How to prevent Deadlock?

* Lock ordering
* Lock timeout
* Avoid nested locks

---

## volatile & Atomic

### 11. What does volatile do?

Provides visibility guarantees.

---

### 12. Does volatile provide thread safety?

No.

It provides visibility, not atomicity.

---

### 13. AtomicInteger vs volatile?

AtomicInteger:

* Atomic operations

volatile:

* Visibility only

---

## Executor Framework

### 14. Why ExecutorService?

Thread reuse and better resource management.

---

### 15. execute() vs submit()?

execute():

* No return value

submit():

* Returns Future

---

### 16. What is Thread Pool?

Collection of reusable worker threads.

---

## Callable & Future

### 17. Runnable vs Callable?

Runnable:

* No return value

Callable:

* Returns value

---

### 18. What is Future?

Represents asynchronous computation result.

---

### 19. Is Future.get() blocking?

Yes.

---

## CompletableFuture

### 20. Why CompletableFuture?

Supports asynchronous task chaining and callbacks.

---

### 21. get() vs join()?

get():

* Checked exception

join():

* Unchecked exception

---

## Thread Communication

### 22. wait() vs sleep()?

wait():

* Releases lock

sleep():

* Does not release lock

---

### 23. notify() vs notifyAll()?

notify():

* Wakes one thread

notifyAll():

* Wakes all waiting threads

---

### 24. Why wait() inside synchronized block?

Because it operates on object's monitor lock.

---

## Concurrency Utilities

### 25. What is CountDownLatch?

Allows threads to wait until count becomes zero.

---

### 26. CountDownLatch vs CyclicBarrier?

CountDownLatch:

* One-time use

CyclicBarrier:

* Reusable

---

### 27. What is Semaphore?

Controls access using permits.

---

### 28. synchronized vs ReentrantLock?

ReentrantLock provides:

* tryLock()
* Fairness
* Interruptible lock acquisition

---

## ThreadLocal

### 29. What is ThreadLocal?

Provides thread-specific storage.

---

### 30. Use cases of ThreadLocal?

* User Context
* Security Context
* Transactions

---

## Thread API

### 31. What does join() do?

Makes current thread wait until another thread completes.

---

### 32. What does interrupt() do?

Sets interrupt flag and requests thread interruption.

---

### 33. stop() vs interrupt()?

stop():

* Unsafe
* Deprecated

interrupt():

* Recommended

---

## Concurrent Collections

### 34. Why HashMap is not thread-safe?

Concurrent modification may corrupt data.

---

### 35. Why ConcurrentHashMap?

Thread-safe with better concurrency.

---

### 36. Hashtable vs ConcurrentHashMap?

Hashtable:

* Full synchronization

ConcurrentHashMap:

* Fine-grained concurrency

---

## BlockingQueue

### 37. What is BlockingQueue?

Thread-safe queue for Producer Consumer scenarios.

---

### 38. put() vs offer()?

put():

* Waits if full

offer():

* Returns immediately

---

### 39. take() vs poll()?

take():

* Waits if empty

poll():

* Returns immediately

---

### 40. Where is BlockingQueue used internally?

ThreadPoolExecutor.
