package com.example.corejava.oops_01;

import com.example.corejava.oops_01.helper.Student;

/**
 * =========================================================
 * Topic: Class vs Object
 * =========================================================
 *
 * CLASS:
 * A class is a blueprint/template used to create objects.
 *
 * OBJECT:
 * An object is an instance of a class.
 *
 * Real World Example:
 * Class  -> Car
 * Object -> BMW, Audi, Tesla
 *
 * =========================================================
 * Important Notes
 * =========================================================
 *
 * 1. Class is a logical entity.
 * 2. Object is a physical entity.
 * 3. Objects occupy memory.
 * 4. One class can create multiple objects.
 *
 * =========================================================
 * Interview Questions & Answers
 * =========================================================
 *
 * Q1. What is a class?
 * Answer:
 * A class is a blueprint for creating objects.
 *
 * Q2. What is an object?
 * Answer:
 * An object is an instance of a class.
 *
 * Q3. Difference between class and object?
 *
 * Class:
 * - Blueprint
 * - Logical entity
 * - No memory allocation
 *
 * Object:
 * - Instance
 * - Physical entity
 * - Memory allocated
 *
 * Q4. Can we create multiple objects from one class?
 * Answer:
 * Yes.
 *
 * =========================================================
 * Output:
 *
 * Student Id   : 101
 * Student Name : Rahul
 *
 * ------------------
 *
 * Student Id   : 102
 * Student Name : Aman
 *
 * =========================================================
 */

public class ClassAndObjectExample {

    public static void main(String[] args) {
        Student student = new Student(1,"veeresh");
        System.out.println(student.getId());
        System.out.println(student.getName());
    }
}
