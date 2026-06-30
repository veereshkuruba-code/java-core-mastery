package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.Circle;
import com.example.corejava.designpatterns_07.helper.Rectangle;
import com.example.corejava.designpatterns_07.helper.Shape;
import com.example.corejava.designpatterns_07.helper.ShapeFactory;

/**
 * =========================================================
 * Topic: Factory Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Factory Pattern is a Creational Design Pattern
 * used to create objects without exposing the
 * object creation logic to the client.
 *
 * Instead of using:
 *
 * new Circle()
 * new Rectangle()
 *
 * Client requests object from Factory.
 *
 * 2. Real-world Example
 *
 * Consider a Vehicle Showroom.
 *
 * Customer:
 *
 * "I want a Car"
 *
 * Showroom creates Car object.
 *
 * Customer does not know how object
 * creation happens internally.
 *
 * Customer
 *     |
 * Factory
 *     |
 * Car / Bike / Truck
 *
 * 3. Important Notes
 *
 * Category:
 *
 * Creational Design Pattern
 *
 * Advantages:
 *
 * - Loose Coupling
 * - Centralized Object Creation
 * - Better Maintainability
 * - Easy Extension
 *
 * Disadvantages:
 *
 * - Additional Classes
 * - Slightly More Complexity
 *
 * 4. Interview Questions
 *
 * Q1: What is Factory Pattern?
 *
 * Answer:
 *
 * A pattern that creates objects without
 * exposing object creation logic.
 *
 * Q2: Why use Factory Pattern?
 *
 * Answer:
 *
 * To reduce tight coupling.
 *
 * Q3: Which SOLID principle does Factory support?
 *
 * Answer:
 *
 * Open Closed Principle.
 *
 * Q4: Difference between Factory and Singleton?
 *
 * Answer:
 *
 * Factory:
 * Creates Objects.
 *
 * Singleton:
 * Restricts Object Creation.
 *
 * Q5: Where is Factory Pattern used in Spring?
 *
 * Answer:
 *
 * BeanFactory
 * ApplicationContext
 *
 * 5. Internal Working
 *
 * Client
 *    |
 * ShapeFactory
 *    |
 * getShape("CIRCLE")
 *    |
 * Circle Object
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 *
 * ShapeFactory
 *      |
 *      +---- Circle Object
 *      |
 *      +---- Rectangle Object
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Object Creation
 *
 * O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Factory creates only one object.
 *
 * False.
 *
 * Trap 2:
 * Client directly creates objects.
 *
 * False.
 *
 * Factory handles creation.
 *
 * Trap 3:
 * Factory and Singleton are same.
 *
 * False.
 *
 * Trap 4:
 * Factory removes polymorphism.
 *
 * False.
 *
 * Factory uses polymorphism heavily.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Factory Pattern
 * - Polymorphism
 * - Centralized Object Creation
 *
 * 10. Output
 *
 * Drawing Circle
 * Drawing Rectangle
 *
 * =========================================================
 */
public class FactoryPatternExample {

    public static void main(String[] args) {

        Shape circle =
                ShapeFactory.getShape("CIRCLE");

        Shape rectangle =
                ShapeFactory.getShape("RECTANGLE");

        circle.draw();

        rectangle.draw();

        Shape triangle= ShapeFactory.getShape("tringle");
        triangle.draw();;
    }
}