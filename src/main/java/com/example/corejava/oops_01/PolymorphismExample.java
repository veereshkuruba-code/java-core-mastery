package com.example.corejava.oops_01;

import com.example.corejava.oops_01.helper.Payment;
import com.example.corejava.oops_01.helper.CreditCardPayment;
import com.example.corejava.oops_01.helper.UPIPayment;

/**
 * =========================================================
 * Topic: Polymorphism
 * =========================================================
 *
 * 1. Definition
 *
 * Polymorphism means "many forms".
 *
 * One object can behave differently
 * in different situations.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Payment System
 *
 * Payment can happen using:
 * - Credit Card
 * - UPI
 * - Net Banking
 *
 * Same method:
 * pay()
 *
 * Different behavior for each payment type.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Types of Polymorphism:
 *
 * 1. Compile-time Polymorphism
 *    - Method Overloading
 *
 * 2. Runtime Polymorphism
 *    - Method Overriding
 *
 * 3. Runtime polymorphism achieved using inheritance.
 * 4. Parent reference can hold child object.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is polymorphism?
 * Answer:
 * One thing behaving in multiple forms.
 *
 * Q2. Types of polymorphism?
 * Answer:
 * - Compile-time polymorphism
 * - Runtime polymorphism
 *
 * Q3. What is method overloading?
 * Answer:
 * Same method name with different parameters.
 *
 * Q4. What is method overriding?
 * Answer:
 * Child class provides implementation
 * of parent class method.
 *
 * Q5. Which polymorphism occurs at runtime?
 * Answer:
 * Method overriding.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * Payment is parent class.
 *
 * CreditCardPayment and UPIPayment
 * override pay() method.
 *
 * =========================================================
 *
 * 6. Output
 *
 * Payment done using Credit Card
 * Payment done using UPI
 *
 * =========================================================
 */

public class PolymorphismExample {

    public static void main(String[] args) {

        Payment payment1 = new CreditCardPayment();
        payment1.pay();

        Payment payment2 = new UPIPayment();
        payment2.pay();
    }
}