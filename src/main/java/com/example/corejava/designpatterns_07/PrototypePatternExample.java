package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.EmployeePrototype;

/**
 * =========================================================
 * Topic: Prototype Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Prototype Pattern is a Creational Design Pattern
 * used to create new objects by cloning existing
 * objects instead of creating them from scratch.
 *
 * It improves performance when object creation
 * is expensive.
 *
 * Category:
 *
 * Creational Design Pattern
 *
 * 2. Real-world Example
 *
 * Consider Employee Onboarding.
 *
 * Existing Employee Template:
 *
 * Employee
 *   |
 * Clone
 *   |
 * New Employee
 *
 * Instead of creating every object from scratch,
 * clone an existing object and modify required
 * fields.
 *
 * 3. Important Notes
 *
 * Advantages:
 *
 * - Faster object creation
 * - Reduces expensive initialization
 * - Hides object creation complexity
 *
 * Disadvantages:
 *
 * - Deep cloning can be complex
 * - Clone maintenance overhead
 *
 * Java Support:
 *
 * Cloneable Interface
 * Object.clone()
 *
 * Types:
 *
 * - Shallow Copy
 * - Deep Copy
 *
 * 4. Interview Questions
 *
 * Q1: What is Prototype Pattern?
 *
 * Answer:
 *
 * A pattern that creates objects by cloning
 * existing objects.
 *
 * Q2: Why use Prototype Pattern?
 *
 * Answer:
 *
 * To avoid expensive object creation.
 *
 * Q3: What is Shallow Copy?
 *
 * Answer:
 *
 * Copies references.
 *
 * Nested objects are shared.
 *
 * Q4: What is Deep Copy?
 *
 * Answer:
 *
 * Creates completely independent copies.
 *
 * Q5: Which interface is used?
 *
 * Answer:
 *
 * Cloneable
 *
 * 5. Internal Working
 *
 * Existing Object
 *       |
 *     clone()
 *       |
 *       v
 * New Object
 *
 * Different Memory Reference
 * Same Data
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 *
 * Employee-1
 *
 * id = 1
 * name = Veeresh
 *
 * address -> 0x100
 *
 * -----------------------------------
 *
 * clone()
 *
 * -----------------------------------
 *
 * Employee-2
 *
 * id = 1
 * name = Veeresh
 *
 * address -> 0x200
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * clone()
 *
 * O(n)
 *
 * n = Object Size
 *
 * Usually faster than creating and
 * initializing a new object.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Clone creates same reference.
 *
 * False.
 *
 * Trap 2:
 * Prototype and Builder are same.
 *
 * False.
 *
 * Trap 3:
 * Shallow Copy creates independent objects.
 *
 * False.
 *
 * Trap 4:
 * Cloneable contains clone() method.
 *
 * False.
 *
 * clone() exists in Object class.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Prototype Pattern
 * - Object Cloning
 * - Independent Objects
 *
 * 10. Output
 *
 * Original :
 * EmployeePrototype{id=1,name='Veeresh'}
 *
 * Clone :
 * EmployeePrototype{id=2,name='Vijay'}
 *
 * =========================================================
 */
public class PrototypePatternExample {

    public static void main(String[] args)
            throws CloneNotSupportedException {

        EmployeePrototype original =
                new EmployeePrototype(
                        1,
                        "Veeresh"
                );

        EmployeePrototype clone =
                (EmployeePrototype) original.clone();

        clone.setId(2);
        clone.setName("Vijay");

        System.out.println("Original :");
        System.out.println(original);

        System.out.println("\nClone :");
        System.out.println(clone);
    }
}