package com.example.corejava.jvm_08;

/**
 * =========================================================
 * Topic: JIT Compiler Example
 * =========================================================
 *
 * 1. Definition
 *
 * JIT stands for:
 *
 * Just-In-Time Compiler
 *
 * JIT is a component of JVM's
 * Execution Engine.
 *
 * It improves Java application performance
 * by converting frequently executed bytecode
 * into native machine code.
 *
 * Without JIT:
 *
 * Bytecode is interpreted line by line.
 *
 * With JIT:
 *
 * Frequently executed code is compiled once
 * and reused.
 *
 * 2. Real-world Example
 *
 * Consider:
 *
 * A loop executing 1 million times.
 *
 * Interpreter:
 *
 * Reads bytecode repeatedly.
 *
 * JIT:
 *
 * Converts frequently executed code into
 * machine code and executes directly.
 *
 * Faster execution.
 *
 * 3. Important Notes
 *
 * JVM Execution Engine contains:
 *
 * 1. Interpreter
 * 2. JIT Compiler
 * 3. Garbage Collector
 *
 * Interpreter:
 *
 * - Reads bytecode line by line
 * - Slower execution
 *
 * JIT Compiler:
 *
 * - Compiles hot code
 * - Generates machine code
 * - Improves performance
 *
 * Hot Code:
 *
 * Frequently executed methods/blocks.
 *
 * 4. Interview Questions
 *
 * Q1: What is JIT Compiler?
 *
 * Answer:
 *
 * Component that converts bytecode
 * into native machine code at runtime.
 *
 * Q2: Why is JIT needed?
 *
 * Answer:
 *
 * To improve Java execution performance.
 *
 * Q3: What is HotSpot JVM?
 *
 * Answer:
 *
 * JVM that identifies frequently executed
 * code and optimizes it using JIT.
 *
 * Q4: Interpreter vs JIT?
 *
 * Answer:
 *
 * Interpreter:
 * Line-by-line execution.
 *
 * JIT:
 * Native machine code generation.
 *
 * Q5: Why does Java become faster after
 * running for some time?
 *
 * Answer:
 *
 * JIT optimizes frequently executed code.
 *
 * 5. Internal Working
 *
 * Java Source
 *      |
 * javac
 *      |
 * Bytecode
 *      |
 * Interpreter
 *      |
 * Hot Method Detected
 *      |
 * JIT Compiler
 *      |
 * Native Machine Code
 *      |
 * Faster Execution
 *
 * 6. Memory Representation
 *
 * JVM
 * ------------------------------------
 *
 * Execution Engine
 *
 * +-------------------+
 * | Interpreter       |
 * +-------------------+
 *
 * +-------------------+
 * | JIT Compiler      |
 * +-------------------+
 *
 * +-------------------+
 * | Garbage Collector |
 * +-------------------+
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * JIT Optimization:
 *
 * Initial Overhead
 *
 * Faster execution afterwards.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * JVM directly executes source code.
 *
 * False.
 *
 * Trap 2:
 * JIT replaces Interpreter completely.
 *
 * False.
 *
 * Both work together.
 *
 * Trap 3:
 * JIT runs before application starts.
 *
 * False.
 *
 * JIT works at runtime.
 *
 * Trap 4:
 * Java is compiled only once.
 *
 * False.
 *
 * javac + JIT Compilation
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * Repeated execution that JVM may
 * optimize using JIT.
 *
 * 10. Output
 *
 * Sum : 49999995000000
 *
 * =========================================================
 */
public class JITCompilerExample {

    public static void main(String[] args) {

        long sum = 0;

        for (int i = 0; i < 10_000_000; i++) {

            sum += i;

        }

        System.out.println(
                "Sum : " + sum);
    }
}