package com.example.corejava.jvm_08;

/**
 * =========================================================
 * Topic: Stack Vs Heap Example
 * =========================================================
 *
 * 1. Definition
 *
 * Stack and Heap are two important JVM
 * memory areas.
 *
 * Stack:
 * Stores method calls, local variables,
 * and references.
 *
 * Heap:
 * Stores objects and instance variables.
 *
 * This is one of the most frequently asked
 * JVM interview questions.
 *
 * 2. Real-world Example
 *
 * Employee employee =
 *      new Employee();
 *
 * Stack:
 * employee reference
 *
 * Heap:
 * Employee Object
 *
 * 3. Important Notes
 *
 * Stack
 *
 * - Stores Local Variables
 * - Stores Method Calls
 * - Stores References
 * - Thread Specific
 * - Faster Access
 *
 * -----------------------------------
 *
 * Heap
 *
 * - Stores Objects
 * - Stores Instance Variables
 * - Shared Across Threads
 * - Managed By Garbage Collector
 *
 * 4. Interview Questions
 *
 * Q1: Difference between Stack and Heap?
 *
 * Answer:
 *
 * Stack:
 * Local Variables
 * Method Calls
 *
 * Heap:
 * Objects
 * Instance Variables
 *
 * Q2: Which memory is faster?
 *
 * Answer:
 *
 * Stack
 *
 * Q3: Which memory is shared?
 *
 * Answer:
 *
 * Heap
 *
 * Q4: Which memory is thread specific?
 *
 * Answer:
 *
 * Stack
 *
 * Q5: Which memory is managed by GC?
 *
 * Answer:
 *
 * Heap
 *
 * Q6: Which error is related to Stack?
 *
 * Answer:
 *
 * StackOverflowError
 *
 * Q7: Which error is related to Heap?
 *
 * Answer:
 *
 * OutOfMemoryError
 *
 * 5. Internal Working
 *
 * Employee employee =
 *      new Employee();
 *
 * Stack
 *      |
 * employee reference
 *      |
 * Heap
 *      |
 * Employee Object
 *
 * 6. Memory Representation
 *
 * Stack
 * -----------------------------------
 *
 * main()
 * age = 25
 * employee ------+
 *
 * -----------------------------------
 *
 * Heap
 * -----------------------------------
 *
 * Employee Object
 * id = 1
 * name = Veeresh
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Stack Push
 * O(1)
 *
 * Stack Pop
 * O(1)
 *
 * Heap Allocation
 * O(1) Average
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Objects are stored in Stack.
 *
 * False.
 *
 * Trap 2:
 * References are stored in Heap.
 *
 * False.
 *
 * References are stored in Stack.
 *
 * Trap 3:
 * Heap is thread specific.
 *
 * False.
 *
 * Trap 4:
 * Garbage Collector cleans Stack.
 *
 * False.
 *
 * GC manages Heap only.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Stack Memory
 * - Heap Memory
 *
 * 10. Output
 *
 * Employee{id=1, name='Veeresh'}
 *
 * =========================================================
 */
public class StackVsHeapExample {

    public static void main(String[] args) {

        int age = 25;

        Employee employee =
                new Employee(
                        1,
                        "Veeresh"
                );

        System.out.println(employee);
    }

    static class Employee {

        private Integer id;

        private String name;

        public Employee(
                Integer id,
                String name) {

            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {

            return "Employee{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    '}';
        }
    }
}