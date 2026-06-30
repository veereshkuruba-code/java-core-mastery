package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: StringBuilder vs StringBuffer
 * =========================================================
 *
 * 1. Definition
 *
 * StringBuilder:
 * Mutable sequence of characters.
 *
 * StringBuffer:
 * Mutable and thread-safe sequence
 * of characters.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * StringBuilder:
 * Single-user text editing.
 *
 * StringBuffer:
 * Multi-user shared editing system
 * requiring synchronization.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * StringBuilder:
 * 1. Mutable
 * 2. Faster
 * 3. Not thread-safe
 * 4. Introduced in Java 5
 *
 * StringBuffer:
 * 1. Mutable
 * 2. Thread-safe
 * 3. Slower due to synchronization
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between StringBuilder
 * and StringBuffer?
 *
 * StringBuilder:
 * - Not thread-safe
 * - Faster
 *
 * StringBuffer:
 * - Thread-safe
 * - Slower
 *
 * Q2. Which is mutable?
 * Answer:
 * Both are mutable.
 *
 * Q3. Which is faster?
 * Answer:
 * StringBuilder
 *
 * Q4. Why StringBuffer is slower?
 * Answer:
 * Due to synchronization.
 *
 * Q5. When to use StringBuilder?
 * Answer:
 * Single-threaded applications.
 *
 * Q6. When to use StringBuffer?
 * Answer:
 * Multi-threaded applications.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Both use internally:
 * - resizable character array
 *
 * StringBuffer methods are synchronized.
 *
 * StringBuilder methods are not synchronized.
 *
 * Hence:
 * StringBuilder performs faster.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * StringBuilder/StringBuffer:
 *
 * Heap:
 * ----------------
 * char[] array
 *
 * Content modifies inside same object.
 *
 * Unlike String:
 * no new object created for every change.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * append() :
 * Average O(1)
 *
 * insert() :
 * O(n)
 *
 * delete() :
 * O(n)
 *
 * =========================================================
 *
 * 8. Code Example
 *
 * Demonstrates:
 * - mutability
 * - append()
 * - modification without new object creation
 *
 * =========================================================
 *
 * 9. Output
 *
 * StringBuilder : Java Programming
 *
 * StringBuffer  : Java Programming
 *
 * =========================================================
 */

public class StringBuilderVsStringBuffer {

    public static void main(String[] args) {

        // StringBuilder Example
        StringBuilder stringBuilder =
                new StringBuilder("Java");

        stringBuilder.append(" Programming");

        System.out.println(
                "StringBuilder : " + stringBuilder
        );

        System.out.println();

        // StringBuffer Example
        StringBuffer stringBuffer =
                new StringBuffer("Java");

        stringBuffer.append(" Programming");

        System.out.println(
                "StringBuffer  : " + stringBuffer
        );
    }
}