package com.example.corejava.jvm_08;

/**
 * =========================================================
 * Topic: JVM Architecture Example
 * =========================================================
 *
 * 1. Definition
 *
 * JVM stands for Java Virtual Machine.
 *
 * JVM is responsible for:
 *
 * - Loading Classes
 * - Managing Memory
 * - Executing Bytecode
 * - Garbage Collection
 *
 * Java follows:
 *
 * Write Once
 * Run Anywhere (WORA)
 *
 * because of JVM.
 *
 * 2. Real-world Example
 *
 * Java Source File
 *
 * Employee.java
 *
 *        |
 *        v
 *
 * javac
 *
 *        |
 *        v
 *
 * Employee.class
 *
 *        |
 *        v
 *
 * JVM
 *
 *        |
 *        v
 *
 * Machine Code
 *
 *        |
 *        v
 *
 * Execution
 *
 * 3. Important Notes
 *
 * JVM is a part of JRE.
 *
 * Java Architecture:
 *
 * JDK
 *  |
 *  +---- JRE
 *          |
 *          +---- JVM
 *
 * JVM Main Components:
 *
 * 1. Class Loader Subsystem
 * 2. Runtime Data Areas
 * 3. Execution Engine
 * 4. Garbage Collector
 * 5. JNI
 * 6. Native Libraries
 *
 * 4. Interview Questions
 *
 * Q1: What is JVM?
 *
 * Answer:
 *
 * JVM is an abstract machine that executes
 * Java bytecode.
 *
 * Q2: Why is Java platform independent?
 *
 * Answer:
 *
 * Bytecode runs on JVM available for
 * different operating systems.
 *
 * Q3: Difference between JVM, JRE and JDK?
 *
 * Answer:
 *
 * JVM:
 * Executes bytecode.
 *
 * JRE:
 * JVM + Libraries.
 *
 * JDK:
 * JRE + Development Tools.
 *
 * Q4: Does JVM execute Java source code?
 *
 * Answer:
 *
 * No.
 *
 * JVM executes bytecode (.class files).
 *
 * Q5: Main components of JVM?
 *
 * Answer:
 *
 * Class Loader
 * Runtime Data Areas
 * Execution Engine
 * Garbage Collector
 *
 * 5. Internal Working
 *
 * Java File
 *     |
 * javac
 *     |
 * Bytecode (.class)
 *     |
 * Class Loader
 *     |
 * Runtime Memory
 *     |
 * Execution Engine
 *     |
 * Machine Code
 *
 * 6. Memory Representation
 *
 * JVM
 * ------------------------------------------------
 *
 * Class Loader
 *
 * Runtime Data Areas
 *      |
 *      +--- Method Area
 *      +--- Heap
 *      +--- Stack
 *      +--- PC Register
 *      +--- Native Method Stack
 *
 * Execution Engine
 *
 * Garbage Collector
 *
 * ------------------------------------------------
 *
 * 7. Time Complexity
 *
 * Not Applicable.
 *
 * JVM Architecture is a runtime model.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * JVM and JDK are same.
 *
 * False.
 *
 * Trap 2:
 * JVM executes .java files.
 *
 * False.
 *
 * JVM executes .class files.
 *
 * Trap 3:
 * Java is platform independent because
 * machine code is portable.
 *
 * False.
 *
 * Bytecode is portable.
 *
 * Trap 4:
 * JRE contains JDK.
 *
 * False.
 *
 * JDK contains JRE.
 *
 * 9. Code Example
 *
 * Simple program executed by JVM.
 *
 * 10. Output
 *
 * JVM Architecture Example
 *
 * =========================================================
 */
public class JVMArchitectureExample {

    public static void main(String[] args) {

        System.out.println(
                "JVM Architecture Example");
    }
}