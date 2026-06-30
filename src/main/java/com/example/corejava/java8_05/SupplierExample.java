package com.example.corejava.java8_05;

import java.util.UUID;
import java.util.function.Supplier;

/**
 * =========================================================
 * Topic: Supplier Example
 * =========================================================
 *
 * 1. Definition
 *
 * Supplier is a predefined Functional Interface
 * introduced in Java 8.
 *
 * It belongs to java.util.function package.
 *
 * Supplier does not accept any input and
 * produces a result.
 *
 * Signature:
 *
 * T get()
 *
 * 2. Real-world Example
 *
 * Consider an OTP Generator.
 *
 * Input:
 * None
 *
 * Output:
 * Generated OTP
 *
 * Supplier generates and supplies values
 * whenever requested.
 *
 * 3. Important Notes
 *
 * - Functional Interface.
 * - Takes no input.
 * - Returns a value.
 * - Opposite of Consumer.
 * - Frequently used for lazy initialization.
 * - Used heavily in Optional API.
 *
 * Package:
 *
 * java.util.function.Supplier
 *
 * Important Method:
 *
 * get()
 *
 * 4. Interview Questions
 *
 * Q1: What is Supplier?
 *
 * Answer:
 * A Functional Interface that supplies
 * data without accepting input.
 *
 * Q2: What is the abstract method of Supplier?
 *
 * Answer:
 *
 * T get()
 *
 * Q3: Difference between Consumer and Supplier?
 *
 * Answer:
 *
 * Consumer:
 * Input -> No Output
 *
 * Supplier:
 * No Input -> Output
 *
 * Q4: Common use cases of Supplier?
 *
 * Answer:
 *
 * - OTP Generation
 * - UUID Generation
 * - Lazy Object Creation
 * - Default Value Creation
 *
 * Q5: Where is Supplier commonly used?
 *
 * Answer:
 *
 * Optional.orElseGet()
 *
 * 5. Internal Working
 *
 * Supplier
 *      |
 *      v
 *    get()
 *      |
 *      v
 *   Generated Value
 *
 * Example:
 *
 * () -> "Java"
 *
 *      |
 *      v
 *
 * "Java"
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * Supplier<String>
 *          |
 *          v
 * () -> "Java"
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * Supplier Creation -> O(1)
 *
 * Execution depends on generation logic.
 *
 * Example:
 *
 * Returning String -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Supplier accepts input.
 *
 * False.
 *
 * Trap 2:
 * Supplier returns void.
 *
 * False.
 *
 * Trap 3:
 * Supplier and Consumer are same.
 *
 * False.
 *
 * They are opposites.
 *
 * Trap 4:
 * Supplier can have multiple abstract methods.
 *
 * False.
 *
 * Functional Interface contains only one.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Supplier
 * - get()
 * - Value Generation
 *
 * 10. Output
 *
 * Technology : Java 8
 *
 * Generated UUID :
 * xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx
 *
 * =========================================================
 */
public class SupplierExample {

    public static void main(String[] args) {

        Supplier<String> technologySupplier =
                () -> "Java 8";

        System.out.println(
                "Technology : "
                        + technologySupplier.get());

        Supplier<String> uuidSupplier =
                () -> UUID.randomUUID().toString();

        System.out.println(
                "\nGenerated UUID :");

        System.out.println(
                uuidSupplier.get());

        Supplier<Student> studentSupplier = ()->new Student("veersh",344);

        System.out.println(studentSupplier.get().getnameantaru());
    }
    static class Student{

        Student(String name,Integer id){
            this.name=name;
            this.id=id;
        }
        private String name;
        private Integer id;

        private String getnameantaru(){
            return  this.name;
        }
    }
}