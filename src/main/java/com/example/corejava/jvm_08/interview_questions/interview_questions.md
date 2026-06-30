# JVM Interview Questions

## JVM Basics

### 1. What is JVM?

Java Virtual Machine that executes bytecode.

---

### 2. Why is Java platform independent?

Because bytecode runs on JVM available for different operating systems.

---

### 3. Difference between JVM, JRE and JDK?

JVM

* Executes Bytecode

JRE

* JVM + Libraries

JDK

* JRE + Development Tools

---

### 4. Does JVM execute Java source code?

No.

JVM executes bytecode.

---

### 5. Main components of JVM?

* Class Loader
* Runtime Data Areas
* Execution Engine
* Garbage Collector

---

# Class Loader

### 6. What is Class Loader?

Loads classes into JVM memory.

---

### 7. Types of Class Loaders?

* Bootstrap
* Platform
* Application

---

### 8. Which Class Loader loads String class?

Bootstrap Class Loader.

---

### 9. Why does String.class.getClassLoader() return null?

Bootstrap Loader is implemented in native code.

---

### 10. What is Parent Delegation Model?

Child delegates loading request to parent first.

---

# JVM Memory

### 11. What are JVM Memory Areas?

* Method Area
* Heap
* Stack
* PC Register
* Native Method Stack

---

### 12. Where are objects stored?

Heap.

---

### 13. Where are local variables stored?

Stack.

---

### 14. Where are static variables stored?

Method Area.

---

### 15. Which memory area is shared?

Heap and Method Area.

---

### 16. Which memory area is thread specific?

* Stack
* PC Register
* Native Method Stack

---

# Stack vs Heap

### 17. Difference between Stack and Heap?

Stack:

* Local Variables
* References

Heap:

* Objects

---

### 18. Which memory is faster?

Stack.

---

### 19. Which memory is managed by GC?

Heap.

---

### 20. Which error occurs in Stack?

StackOverflowError.

---

### 21. Which error occurs in Heap?

OutOfMemoryError.

---

# Garbage Collection

### 22. What is Garbage Collection?

Automatic memory cleanup mechanism.

---

### 23. Which memory area does GC clean?

Heap.

---

### 24. Can we force GC?

No.

Only request using System.gc().

---

### 25. What makes an object eligible for GC?

Object becomes unreachable.

---

### 26. Is System.gc() guaranteed?

No.

---

### 27. Is finalize() guaranteed?

No.

Deprecated.

---

# JIT Compiler

### 28. What is JIT Compiler?

Converts hot bytecode into machine code.

---

### 29. Why is JIT required?

Performance optimization.

---

### 30. Interpreter vs JIT?

Interpreter:

Line By Line

JIT:

Machine Code

---

### 31. Why does Java become faster after some time?

JIT optimizes frequently executed code.

---

# Memory Leak

### 32. Can Java have memory leaks?

Yes.

---

### 33. If GC exists, why memory leaks happen?

Objects remain reachable.

---

### 34. Common causes of memory leaks?

* Static Collections
* ThreadLocal
* Unclosed Resources

---

### 35. Which error may result from memory leak?

OutOfMemoryError.

---

# OutOfMemoryError

### 36. What is OutOfMemoryError?

JVM cannot allocate memory.

---

### 37. Is OutOfMemoryError an Exception?

No.

It is an Error.

---

### 38. Most common cause of OOME?

Memory Leak.

---

### 39. Can OOME be caught?

Yes, but recovery is difficult.

---

# StackOverflowError

### 40. What causes StackOverflowError?

Infinite Recursion.

---

### 41. Difference between StackOverflowError and OutOfMemoryError?

StackOverflowError

* Stack Full

OutOfMemoryError

* Heap Full

---

# Top JVM Interview Questions

1. JVM vs JRE vs JDK
2. JVM Architecture
3. Class Loader and Parent Delegation
4. JVM Memory Areas
5. Heap vs Stack
6. Garbage Collection
7. JIT Compiler
8. Memory Leak in Java
9. OutOfMemoryError
10. StackOverflowError
