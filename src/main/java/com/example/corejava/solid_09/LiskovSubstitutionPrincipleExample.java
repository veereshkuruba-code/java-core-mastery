package com.example.corejava.solid_09;

import com.example.corejava.solid_09.helper.Bird;
import com.example.corejava.solid_09.helper.Eagle;
import com.example.corejava.solid_09.helper.Penguin;

/**
 * =========================================================
 * Topic: Liskov Substitution Principle (LSP)
 * =========================================================
 *
 * 1. Definition
 *
 * Objects of a superclass should be replaceable
 * with objects of its subclasses without
 * breaking application behavior.
 *
 * If Child cannot properly behave like Parent,
 * inheritance is wrong.
 *
 * 2. Real-world Example
 *
 * Bird
 *   |
 * Eagle
 * Penguin
 *
 * If Bird has fly() method:
 *
 * Eagle -> Can Fly
 * Penguin -> Cannot Fly
 *
 * Then Penguin is not a proper substitute
 * for Bird.
 *
 * LSP is violated.
 *
 * 3. Important Notes
 *
 * Parent Class Contract:
 *
 * Child classes must honor it.
 *
 * Child should not:
 *
 * - Remove behavior
 * - Break behavior
 * - Throw unsupported exceptions
 *
 * Benefits:
 *
 * - Better Inheritance Design
 * - Better Polymorphism
 * - Fewer Runtime Issues
 *
 * 4. Interview Questions
 *
 * Q1: What is LSP?
 *
 * Answer:
 *
 * Child objects should replace parent objects
 * without affecting correctness.
 *
 * Q2: Why is Bird-Penguin example famous?
 *
 * Answer:
 *
 * Penguin cannot perform fly behavior.
 *
 * Therefore inheritance is wrong.
 *
 * Q3: What happens when LSP is violated?
 *
 * Answer:
 *
 * Runtime failures and incorrect design.
 *
 * Q4: How to fix Bird-Penguin problem?
 *
 * Answer:
 *
 * Separate Flyable behavior.
 *
 * 5. Internal Working
 *
 * Bird
 *   |
 * ----------------
 * |              |
 * Eagle      Penguin
 *
 * Both can safely replace Bird.
 *
 * No broken behavior.
 *
 * 6. Memory Representation
 *
 * Heap
 * -----------------------------------
 *
 * Bird bird1 = new Eagle();
 *
 * Bird bird2 = new Penguin();
 *
 * Polymorphism Works Correctly
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Not Applicable.
 *
 * Design Principle.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Every inheritance relationship is valid.
 *
 * False.
 *
 * Trap 2:
 * LSP only applies to interfaces.
 *
 * False.
 *
 * Trap 3:
 * Child can remove parent behavior.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Proper Inheritance
 * - LSP Compliance
 *
 * 10. Output
 *
 * Eagle Is A Bird
 *
 * Penguin Is A Bird
 *
 * =========================================================
 */
public class LiskovSubstitutionPrincipleExample {

    public static void main(String[] args) {

        Bird eagle = new Eagle();

        Bird penguin = new Penguin();

        eagle.display();

        penguin.display();

        /*
        How do you solve LSP violations?

        1. Fix wrong inheritance hierarchy.

        2. Extract behavior into interfaces.

        3. Parent should contain only common behavior.

        4. Child must fully honor parent contract.

         */

    }
}