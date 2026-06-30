package com.example.corejava.jvm_08;

/**
 * =========================================================
 * Topic: JVM Memory Areas Example
 * =========================================================
 *
 * 1. Definition
 *
 * JVM Runtime Memory is divided into multiple
 * memory areas.
 *
 * Each memory area has a specific purpose.
 *
 * JVM Memory Areas:
 *
 * 1. Method Area
 * 2. Heap
 * 3. Stack
 * 4. PC Register
 * 5. Native Method Stack
 *
 * This is one of the most important JVM
 * interview topics.
 *
 * 2. Real-world Example
 *
 * Employee employee = new Employee();
 *
 * Heap:
 * Employee Object
 *
 * Stack:
 * employee reference variable
 *
 * Method Area:
 * Employee.class metadata
 *
 * 3. Important Notes
 *
 * Method Area
 *
 * Stores:
 *
 * - Class Metadata
 * - Static Variables
 * - Runtime Constant Pool
 *
 * -----------------------------------
 *
 * Heap
 *
 * Stores:
 *
 * - Objects
 * - Instance Variables
 *
 * Shared by all threads.
 *
 * -----------------------------------
 *
 * Stack
 *
 * Stores:
 *
 * - Method Calls
 * - Local Variables
 * - References
 *
 * One Stack Per Thread.
 *
 * -----------------------------------
 *
 * PC Register
 *
 * Stores:
 *
 * Current instruction being executed.
 *
 * One Per Thread.
 *
 * -----------------------------------
 *
 * Native Method Stack
 *
 * Stores:
 *
 * Native Method Information.
 *
 * Example:
 *
 * C
 * C++
 * JNI Calls
 *
 * 4. Interview Questions
 *
 * Q1: What are JVM Memory Areas?
 *
 * Answer:
 *
 * Method Area
 * Heap
 * Stack
 * PC Register
 * Native Method Stack
 *
 * Q2: Which memory area stores objects?
 *
 * Answer:
 *
 * Heap
 *
 * Q3: Which memory area stores local variables?
 *
 * Answer:
 *
 * Stack
 *
 * Q4: Which memory area is shared by all threads?
 *
 * Answer:
 *
 * Heap
 * Method Area
 *
 * Q5: Which memory area is thread specific?
 *
 * Answer:
 *
 * Stack
 * PC Register
 * Native Method Stack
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
 * Method Area
 *      |
 * Employee.class
 *
 * 6. Memory Representation
 *
 * JVM Memory
 * ------------------------------------------------
 *
 * Method Area
 * -----------------------
 * Employee.class
 * Static Variables
 * Constant Pool
 *
 * ------------------------------------------------
 *
 * Heap
 * -----------------------
 * Employee Object
 * Student Object
 * String Objects
 *
 * ------------------------------------------------
 *
 * Stack (Thread-1)
 * -----------------------
 * main()
 * method1()
 *
 * ------------------------------------------------
 *
 * PC Register
 *
 * ------------------------------------------------
 *
 * Native Method Stack
 *
 * ------------------------------------------------
 *
 * 7. Time Complexity
 *
 * Object Creation
 *
 * O(1)
 *
 * Stack Push/Pop
 *
 * O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Objects are stored in Stack.
 *
 * False.
 *
 * Objects live in Heap.
 *
 * Trap 2:
 * Local variables live in Heap.
 *
 * False.
 *
 * Stored in Stack.
 *
 * Trap 3:
 * Heap is thread specific.
 *
 * False.
 *
 * Heap is shared.
 *
 * Trap 4:
 * Static variables are stored in Heap.
 *
 * False.
 *
 * Stored in Method Area.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Heap Memory
 * - Stack Memory
 * - Method Area Usage
 *
 * 10. Output
 *
 * Employee Created
 *
 * =========================================================
 */
public class JVMMemoryAreasExample {

    private static String COMPANY =
            "OpenAI";

    public static void main(String[] args) {

        Employee employee =
                new Employee(
                        1,
                        "Veeresh"
                );

        System.out.println(
                "Employee Created");

        System.out.println(employee);

        System.out.println(COMPANY);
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