package com.example.corejava.collections_03;

import java.util.Stack;

/**
 * =========================================================
 * Topic: Stack
 * =========================================================
 *
 * 1. Definition
 *
 * Stack is a linear data structure
 * that follows:
 *
 * LIFO
 *
 * Last In First Out
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Stack of plates.
 *
 * Last plate added
 * gets removed first.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Stack follows LIFO principle.
 *
 * 2. Stack extends Vector class.
 *
 * 3. Stack is synchronized.
 *
 * 4. Main methods:
 * - push()
 * - pop()
 * - peek()
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is Stack?
 * Answer:
 * LIFO data structure.
 *
 * Q2. Which principle Stack follows?
 * Answer:
 * Last In First Out.
 *
 * Q3. Which class Stack extends?
 * Answer:
 * Vector class.
 *
 * Q4. Difference between peek() and pop()?
 *
 * peek():
 * - returns top element
 * - does not remove
 *
 * pop():
 * - returns top element
 * - removes element
 *
 * Q5. Is Stack synchronized?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Stack internally extends:
 *
 * Vector
 *
 * ---------------------------------------------------------
 *
 * Elements added and removed
 * from top.
 *
 * push():
 * adds at top
 *
 * pop():
 * removes from top
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Top
 * ↓
 * ----------------
 * Docker
 * Spring Boot
 * Java
 * ----------------
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * push()      -> O(1)
 * pop()       -> O(1)
 * peek()      -> O(1)
 * search()    -> O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Is Stack legacy class?
 * Answer:
 * Yes.
 *
 * Q2. Modern alternative for Stack?
 * Answer:
 * Deque / ArrayDeque.
 *
 * Q3. Why Stack not preferred now?
 * Answer:
 * Because Vector synchronization
 * causes performance overhead.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - push()
 * - pop()
 * - peek()
 * - LIFO behavior
 *
 * =========================================================
 *
 * 10. Output
 *
 * Stack :
 * [Java, Spring Boot, Docker]
 *
 * Top Element :
 * Docker
 *
 * Removed Element :
 * Docker
 *
 * Stack After Pop :
 * [Java, Spring Boot]
 *
 * =========================================================
 */

public class StackExample {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        // push()
        stack.push("Java");
        stack.push("Spring Boot");
        stack.push("Docker");

        System.out.println(
                "Stack : "
                        + stack
        );

        System.out.println();

        // peek()
        System.out.println(
                "Top Element : "
                        + stack.peek()
        );

        System.out.println();

        // pop()
        System.out.println(
                "Removed Element : "
                        + stack.pop()
        );

        System.out.println();

        System.out.println(
                "Stack After Pop : "
                        + stack
        );

        Stack<Integer> integers = new Stack<>();
        integers.add(1);
        integers.push(2);
        integers.push(4);
        integers.push(4);
        integers.push(5);
        System.out.println(integers);
        System.out.println(integers.peek());
        System.out.println(integers);
        integers.pop();
        System.out.println(integers);

    }
}