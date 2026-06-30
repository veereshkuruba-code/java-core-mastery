package com.example.corejava.oops_01;

import com.example.corejava.oops_01.helper.AnimalInterface;
import com.example.corejava.oops_01.helper.DogInterface;

/**
 * =========================================================
 * Topic: Interface vs Abstract Class
 * =========================================================
 *
 * 1. Definition
 *
 * Interface:
 * Used to achieve complete abstraction.
 *
 * Abstract Class:
 * Used to achieve partial abstraction.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Interface:
 * Remote Control
 *
 * Different TVs implement same remote functions.
 *
 * Abstract Class:
 * Vehicle
 *
 * Different vehicles share common behavior.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Interface:
 * 1. Supports multiple inheritance.
 * 2. Contains abstract methods.
 * 3. Variables are public static final by default.
 *
 * Abstract Class:
 * 1. Supports partial abstraction.
 * 2. Can contain abstract + normal methods.
 * 3. Can have constructors.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between interface and abstract class?
 *
 * Interface:
 * - Full abstraction
 * - Multiple inheritance supported
 * - No constructor
 *
 * Abstract Class:
 * - Partial abstraction
 * - Single inheritance
 * - Constructor allowed
 *
 * Q2. Which keyword used for interface inheritance?
 * Answer:
 * implements
 *
 * Q3. Can interface contain variables?
 * Answer:
 * Yes. They are public static final by default.
 *
 * Q4. Can abstract class contain concrete methods?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * AnimalInterface contains:
 * - makeSound()
 *
 * DogInterface implements interface
 * and provides implementation.
 *
 * =========================================================
 *
 * 6. Output
 *
 * Dog is barking
 *
 * =========================================================
 */

public class InterfaceVsAbstractClass {

    public static void main(String[] args) {

        AnimalInterface animal = new DogInterface();

        animal.makeSound();
    }
}