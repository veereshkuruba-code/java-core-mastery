# JVM Notes

## What is JVM?

JVM (Java Virtual Machine) is an abstract machine responsible for executing Java bytecode.

Responsibilities:

* Class Loading
* Memory Management
* Bytecode Execution
* Garbage Collection

---

# JDK vs JRE vs JVM

JDK

* Java Development Kit
* Used for Development

Contains:

* JRE
* javac
* javadoc
* jar

---

JRE

* Java Runtime Environment

Contains:

* JVM
* Runtime Libraries

---

JVM

* Executes Bytecode
* Memory Management
* Garbage Collection

---

# JVM Architecture

Java Source (.java)

↓

javac

↓

Bytecode (.class)

↓

Class Loader

↓

Runtime Data Areas

↓

Execution Engine

↓

Machine Code

---

# Class Loader

Loads classes into JVM memory.

Types:

1. Bootstrap Class Loader
2. Platform Class Loader
3. Application Class Loader

---

# Bootstrap Class Loader

Loads:

* java.lang.*
* java.util.*
* java.io.*

Examples:

* String
* Object
* Integer

---

# Platform Class Loader

Loads JDK internal libraries.

---

# Application Class Loader

Loads:

* Project Classes
* Maven Dependencies
* Spring Boot Classes

---

# Parent Delegation Model

Application Loader
|
Platform Loader
|
Bootstrap Loader

Parent gets first chance to load class.

---

# JVM Memory Areas

1. Method Area
2. Heap
3. Stack
4. PC Register
5. Native Method Stack

---

# Method Area

Stores:

* Class Metadata
* Static Variables
* Runtime Constant Pool

Shared Across Threads

---

# Heap

Stores:

* Objects
* Instance Variables

Shared Across Threads

Managed by Garbage Collector.

---

# Stack

Stores:

* Local Variables
* Method Calls
* References

One Stack Per Thread.

---

# PC Register

Stores current instruction being executed.

Thread Specific.

---

# Native Method Stack

Used for JNI and native methods.

Thread Specific.

---

# Stack vs Heap

Stack

* Local Variables
* References
* Faster
* Thread Specific

Heap

* Objects
* Shared
* GC Managed

---

# Garbage Collection

Automatic memory cleanup mechanism.

Works On:

* Heap

Does Not Work On:

* Stack
* PC Register
* Native Method Stack

---

# Object Eligible For GC

1. Null Reference

```java
employee = null;
```

2. Reassigned Reference

```java
employee = new Employee();
```

3. Anonymous Object

```java
new Employee();
```

4. Island Of Isolation

---

# System.gc()

Requests JVM to run GC.

Not guaranteed.

---

# JIT Compiler

JIT = Just In Time Compiler

Purpose:

Convert frequently executed bytecode into machine code.

Benefits:

* Faster Execution
* Runtime Optimization

---

# Interpreter vs JIT

Interpreter

* Line By Line Execution

JIT

* Native Machine Code

---

# Memory Leak

Memory Leak occurs when objects are still reachable but no longer useful.

GC cannot remove reachable objects.

Common Causes:

* Static Collections
* ThreadLocal
* Unclosed Resources
* Event Listeners

---

# OutOfMemoryError

Occurs when JVM cannot allocate memory.

Common Causes:

* Memory Leak
* Huge Collections
* Infinite Object Creation

Example:

```java
while(true){
    list.add(new Object());
}
```

---

# StackOverflowError

Occurs when stack memory is exhausted.

Usually caused by recursion.

Example:

```java
public void test() {
    test();
}
```

---

# JVM Interview Revision

Method Area

* Class Metadata
* Static Variables

Heap

* Objects

Stack

* Local Variables
* References

GC

* Heap Only

JIT

* Performance Optimization

OOME

* Heap Full

StackOverflowError

* Stack Full
