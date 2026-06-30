package com.example.corejava.oops_01;

import com.example.corejava.oops_01.helper.Dog;

/**
 * =========================================================
 * Topic: Inheritance
 * =========================================================
 *
 * 1. Definition
 *
 * Inheritance is a mechanism where one class
 * acquires properties and behaviors of another class.
 *
 * Parent Class -> Super Class
 * Child Class  -> Sub Class
 *
 * Keyword used:
 * extends
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Animal -> Parent
 * Dog    -> Child
 *
 * Dog can use properties/methods of Animal.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Promotes code reusability.
 * 2. Reduces duplicate code.
 * 3. Supports method overriding.
 * 4. Achieved using extends keyword.
 *
 * Types:
 * - Single Inheritance
 * - Multilevel Inheritance
 * - Hierarchical Inheritance
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is inheritance?
 * Answer:
 * Acquiring properties and methods
 * from parent class.
 *
 * Q2. Which keyword is used for inheritance?
 * Answer:
 * extends
 *
 * Q3. Advantages of inheritance?
 * Answer:
 * - Code reuse
 * - Cleaner code
 * - Better maintainability
 *
 * Q4. Does Java support multiple inheritance?
 * Answer:
 * No through class.
 * Yes through interface.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * Animal class contains eat() method.
 * Dog class inherits Animal class
 * and contains bark() method.
 *
 * =========================================================
 *
 * 6. Output
 *
 * Animal is eating
 * Dog is barking
 *
 * =========================================================
 */

public class InheritanceExample {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.eat();
        dog.bark();
    }
}