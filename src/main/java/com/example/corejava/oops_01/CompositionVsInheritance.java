package com.example.corejava.oops_01;

import com.example.corejava.oops_01.helper.Car;

/**
 * =========================================================
 * Topic: Composition vs Inheritance
 * =========================================================
 *
 * 1. Definition
 *
 * Composition:
 * One class contains another class object.
 *
 * HAS-A relationship.
 *
 * Inheritance:
 * One class inherits another class.
 *
 * IS-A relationship.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Composition:
 * Car HAS-A Engine
 *
 * Inheritance:
 * Dog IS-A Animal
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Composition:
 * 1. Achieved using object creation.
 * 2. Loosely coupled.
 * 3. More flexible.
 * 4. Preferred over inheritance.
 *
 * Inheritance:
 * 1. Achieved using extends keyword.
 * 2. Tightly coupled.
 * 3. Supports code reuse.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is composition?
 * Answer:
 * One class contains another class object.
 *
 * Q2. What is inheritance?
 * Answer:
 * One class acquires properties
 * of another class.
 *
 * Q3. Difference between composition and inheritance?
 *
 * Composition:
 * - HAS-A relationship
 * - Flexible
 * - Loose coupling
 *
 * Inheritance:
 * - IS-A relationship
 * - Tight coupling
 * - Less flexible
 *
 * Q4. Which is preferred?
 * Answer:
 * Composition is preferred over inheritance.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * Car class contains Engine object.
 *
 * Car HAS-A Engine.
 *
 * =========================================================
 *
 * 6. Output
 *
 * Car is starting
 * Engine started
 *
 * =========================================================
 */

public class CompositionVsInheritance {

    public static void main(String[] args) {

        Car car = new Car();

        car.startCar();
    }
}