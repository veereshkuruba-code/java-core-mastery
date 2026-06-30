package com.example.corejava.oops_01;

/**
 * =========================================================
 * Topic: Pass By Value
 * =========================================================
 *
 * 1. Definition
 *
 * Java is always pass by value.
 *
 * A copy of variable is passed to method.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Giving photocopy of document
 * instead of original document.
 *
 * Changes in photocopy do not affect original.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Primitive variables:
 *    Copy of value is passed.
 *
 * 2. Object references:
 *    Copy of reference is passed.
 *
 * 3. Original object can be modified
 *    using copied reference.
 *
 * 4. Reference itself cannot be changed
 *    outside method.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Is Java pass by value or pass by reference?
 * Answer:
 * Java is always pass by value.
 *
 * Q2. What happens for primitive variables?
 * Answer:
 * Copy of value is passed.
 *
 * Q3. What happens for objects?
 * Answer:
 * Copy of reference is passed.
 *
 * Q4. Can method change original object?
 * Answer:
 * Yes, using copied reference.
 *
 * Q5. Can method change original reference?
 * Answer:
 * No.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * Primitive example:
 * Original value not modified.
 *
 * Object example:
 * Original object data modified.
 *
 * =========================================================
 *
 * 6. Output
 *
 * Primitive Value : 10
 *
 * Student Name : Updated Name
 *
 * =========================================================
 */

public class PassByValueExample {

    public static void main(String[] args) {

        // Primitive Example
        int number = 10;

        modifyPrimitive(number);

        System.out.println(
                "Primitive Value : " + number
        );

        System.out.println();

        // Object Example
        Student student = new Student("Veeresh");

        modifyObject(student);

        System.out.println(
                "Student Name : " + student.name
        );

        changeReferance(student);
        System.out.println("123->"+student.name);
    }

    // Primitive
    public static void modifyPrimitive(int value) {

        value = 50;
    }

    // Object
    public static void modifyObject(Student student) {

        student.name = "Updated Name";
    }

    // Helper Class
    static class Student {

        String name;

        public Student(String name) {
            this.name = name;
        }
    }

    public static void changeReferance(Student ss){
        System.out.println("before "+ss.name);
        ss= new Student("new veeresh");
        System.out.println("after "+ ss.name);
    }
}